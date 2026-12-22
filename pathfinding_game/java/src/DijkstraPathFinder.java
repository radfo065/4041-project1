import java.util.Dictionary;
import java.util.Hashtable;
import java.util.LinkedList;

import static java.lang.Math.min;

public class DijkstraPathFinder {

//  private LinkedList<String[]> correctPath;
  private int[] correctPath;
  private Dictionary<Integer, int[][]> nodes; //several paths from a single node, with different costs
  private int numNodes;
  private Dictionary<Integer, int[]> visitedList; //<node#(to), {(from-node), cost}>. A node is present when visited
  private LinkedList<int[]> priorityQueue;

  public DijkstraPathFinder(Dictionary<Integer, int[][]> nodes) {
    this.nodes = nodes;
    numNodes = nodes.size();
    correctPath = new int[numNodes]; //max path size
    visitedList = new Hashtable<>();
    priorityQueue = new LinkedList<>();
    displayGraph(nodes); //TODO: testing line
  }

  // Meant to be run on weighted graphs
  // assumes start position is 1
  // to navigate from start node 1 to end node 0
  public int[] findCorrectPath() {
    //start at node 1, selecting cheapest
    int currentNodeNum = 1;
    int getNode = 0; //the index to get the node from our edges
    int getCost = 1; //the index to get the cost from our edges
    //note that node structure is edge#(index), (to, cost)
    int[][] currentNode;
    int numEdges;
    int[] currentEdge = {1, 0};
    int prevNodeNum = -1; //from "nowhere"
    boolean thisNodeVisited;
    int index = 0;

    //node 1, from nowhere, no cost.
    visitedList.put(currentNodeNum, new int[] {prevNodeNum, currentEdge[getCost]});
    thisNodeVisited = true;
//    correctPath[index++] = currentNodeNum;//TODO: actually, build this later based on visisted list
    currentNode = nodes.get(currentNodeNum);
    numEdges = currentNode.length;
    if (numEdges < 1) { //if there are no paths from the start node
      return new int[] {}; //failed to find a path. or {-1, -1, -1}?
    }
    priorityQueue.addFirst(currentNode[0]); //add the first edge to the queue
    //add the rest of the edges to the queue

    for (int edge = 1; edge < numEdges; edge++) {
      //note that node structure is edge#, (to, cost)
      if (currentNode[edge][getCost] < priorityQueue.getFirst()[getCost]) {
        priorityQueue.addFirst(currentNode[edge]);
      } else {
        //cycle through until we find correct spot
        //because it wasn't the first spot, start at 1
        for (int idx = 1; idx < priorityQueue.size(); idx++) {
          if (currentNode[edge][getCost] < priorityQueue.get(idx)[getCost]) {
            priorityQueue.add(idx, currentNode[edge]);
          }
        }
      }
    }

    while (visitedList.get(0) == null) { //while we haven't reached the end node
      //repeat above process, now using the priority queue
      while (thisNodeVisited && !priorityQueue.isEmpty()) {
        currentEdge = priorityQueue.pop(); //is there a difference between "pop" and "remove"?
        prevNodeNum = currentNodeNum;
        currentNodeNum = currentEdge[getNode];
        currentNode = nodes.get(currentNodeNum);
        thisNodeVisited = (visitedList.get(currentEdge[getNode]) != null); //"have we been to here before?"
      }
      //exits: haven't visited this node, and/or pQ is empty

      if (priorityQueue.isEmpty() && thisNodeVisited) {
        return new int[] {}; //failed to find a path. or {-1, -1, -1}?
      }

      else {
        //say we've visited (this node, (from previous, its cost.))
        visitedList.put(currentNodeNum, new int[]{prevNodeNum, currentEdge[getCost]});
        thisNodeVisited = true;
//        correctPath[index++] = currentNodeNum;//TODO: actually, build this later based on visisted list

        numEdges = currentNode.length;
        //add current path cost to outgoing nodes
        for (int idx = 0; idx < numEdges; idx++) {
          currentNode[idx][getCost] += currentEdge[getCost];
        }

        for (int edge = 0; edge < numEdges; edge++) {
          if (priorityQueue.isEmpty()) {
            priorityQueue.addFirst(currentNode[edge]);
          } else if (currentNode[edge][getCost] < priorityQueue.getFirst()[getCost]) {
            priorityQueue.addFirst(currentNode[edge]);
          } else {
            //cycle through until we find correct spot
            //because it wasn't the first spot, start at 1
            int queueSize = priorityQueue.size();
            for (int idx = 1; idx < queueSize; idx++) {
              if (currentNode[edge][getCost] < priorityQueue.get(idx)[getCost]) {
                priorityQueue.add(idx, currentNode[edge]);
              }
            }
          }
        }
        //end priorityQueue additions
      }
      //finish visiting this nodepriorityQueue.size();
    }
    //end while loop

    //create correctPath
    currentEdge = visitedList.get(0);
    correctPath[index++] = currentEdge[getNode];
    while (currentEdge[getNode] != 1) {
      currentEdge = visitedList.get(currentEdge[getNode]);
      correctPath[index++] = currentEdge[getNode];
    }
    for (int i = index; i > (index/2); i--){
      int temp = correctPath[index-i];
      correctPath[index-i] = correctPath[i];
      correctPath[i] = temp;
    }

    displayPath(correctPath); //TODO: testing line
//    displayGraph(visitedList);
    return correctPath;
  }



  //vestigial for testing purposes.
  private void displayPath(int[] input) {
    int length = input.length;
    for (int i = 0; i < length-1; i++) {
      System.out.print(input[i] + " -> ");
    }
    System.out.println(input[length-1]);
  }

  private void displayGraph(Dictionary<Integer, int[][]> input) {
    int size = input.size(); //nodes 0 through (size-1)
    int getNode = 0; //the index to get the node from our edges
    int getCost = 1; //the index to get the cost from our edges
    int numEdges;
    int[][] currentNode;

    //note that node structure is edge#(from), (to, cost)
    for (int currentNodeNum = 1; currentNodeNum < size; currentNodeNum++) {
      currentNode = input.get(currentNodeNum);
      numEdges = currentNode.length;
      System.out.println(currentNodeNum + " ->");
      for (int edge = 0; edge < numEdges; edge++) {
        System.out.println("\tTo node: " + currentNode[edge][getNode] +
                           "\tAt cost: " + currentNode[edge][getCost]);
      }
    }
    //want the end node, 0, to be displayed last.
    currentNode = input.get(0);
    numEdges = currentNode.length;
    System.out.println(0 + " ->");
    for (int edge = 0; edge < numEdges; edge++) {
      System.out.println("\tTo node: " + currentNode[edge][getNode] +
          "\tAt cost: " + currentNode[edge][getCost]);
    }
  }

}
