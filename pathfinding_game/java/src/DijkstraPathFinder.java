import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.LinkedList;

import static java.lang.Math.min;

public class DijkstraPathFinder {

//  private LinkedList<String[]> correctPath;

  static int getEdgeNode = 0; //the index to get the node from our edges
  static int getEdgeCost = 1; //the index to get the cost from our edges
  static int getToNode = 0; //the index to get the node from our queue nodes
  static int getFromNode = 1; //the index to get the node from our queue nodes
  static int getPathCost = 2; //the index to get the cost from our queue nodes
  private int[] correctPath;
  private Dictionary<Integer, int[][]> nodes; //several paths from a single node, with different costs
  private int numNodes;
  private Dictionary<Integer, int[]> visitedList; //<node#(to), {(from-node), cost}>. A node is present when visited
  private LinkedList<int[]> priorityQueue; //{to-node, from-node, cost}

  public DijkstraPathFinder(Dictionary<Integer, int[][]> nodes) {
    this.nodes = new Hashtable<>();
    //need to clone nodes because we're changing it.
    Enumeration<Integer> keys = nodes.keys();
    int[][] edges;
    int[][] edgesClone;
    Integer key;
    while (keys.hasMoreElements()) {
      key = keys.nextElement();
      edges = nodes.get(key);
      edgesClone = edges.clone(); //clone outer
      for (int i = 0; i < edgesClone.length; i++) {
        edgesClone[i] = edges[i].clone(); //clone inner
      }
      this.nodes.put(key, edgesClone); //set into our clone Dictionary
    }
    numNodes = this.nodes.size();
    correctPath = new int[numNodes]; //max path size
    visitedList = new Hashtable<>();
    priorityQueue = new LinkedList<>();
//    displayGraph(this.nodes); //TODO: testing line
  }

  // Meant to be run on weighted graphs
  // assumes start position is 1
  // to navigate from start node 1 to end node 0
  public int[] findCorrectPath() {
    //start at node 1, selecting cheapest
    int currentNodeNum = 1;
    //note that node structure is edge#(index), (to, cost)
    int[][] currentNode;
    int numEdges;
    int[] currentEdge = {1, 0};
    int prevNodeNum = -1; //from "nowhere"
    int[] queueNode;
    boolean thisNodeVisited;

    //node 1, from nowhere, no cost.
    visitedList.put(currentNodeNum, new int[] {prevNodeNum, currentEdge[getEdgeCost]});
    thisNodeVisited = true;

    currentNode = nodes.get(currentNodeNum);
    numEdges = currentNode.length;

    if (numEdges < 1) { //if there are no paths from the start node
      return new int[] {}; //failed to find a path. or {-1, -1, -1}?
    }

    currentEdge = currentNode[0];
    //add the first edge to the queue
    priorityQueue.addFirst(new int[] {currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
    //add the rest of the edges to the queue

    for (int edge = 1; edge < numEdges; edge++) {
      //note that node structure is edge#, (to, cost)
      if (currentNode[edge][getEdgeCost] < priorityQueue.getFirst()[getPathCost]) {
        currentEdge = currentNode[edge];
        priorityQueue.addFirst(new int[] {currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
      } else {
        //cycle through until we find correct spot
        //because it wasn't the first spot, start at 1
        for (int idx = 1; idx < priorityQueue.size(); idx++) {
          if (currentNode[edge][getEdgeCost] < priorityQueue.get(idx)[getPathCost]) {
            currentEdge = currentNode[edge];
            priorityQueue.add(idx, new int[] {currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
          }
        }
      }
    } //finish adding edges from node 1
    prevNodeNum = currentNodeNum;

    while (visitedList.get(0) == null) { //while we haven't reached the end node
      //repeat above process, now using the priority queue
      while (thisNodeVisited && !priorityQueue.isEmpty()) {
        queueNode = priorityQueue.pop(); //is there a difference between "pop" and "remove"?
        currentEdge[getEdgeNode] = queueNode[getFromNode];
        currentEdge[getEdgeCost] = queueNode[getPathCost];
        prevNodeNum = queueNode[0];
        currentNodeNum = currentEdge[getEdgeNode];
        currentNode = nodes.get(currentNodeNum);
        thisNodeVisited = (visitedList.get(currentEdge[getEdgeNode]) != null); //"have we been to here before?"
      }
      //exits: haven't visited this node, and/or pQ is empty

      if (priorityQueue.isEmpty() && thisNodeVisited) {
        return new int[] {}; //failed to find a path. or {-1, -1, -1}?
      }
      else {
        //say we've visited (this node, (from previous, its cost.))
        visitedList.put(currentNodeNum, new int[]{prevNodeNum, currentEdge[getEdgeCost]});
        thisNodeVisited = true;

        numEdges = currentNode.length;
        //add current path cost to outgoing nodes
        for (int idx = 0; idx < numEdges; idx++) {
          currentNode[idx][getEdgeCost] += currentEdge[getEdgeCost];
        }

        addEdgesToPriorityQueue(numEdges, currentNodeNum);
        //end priorityQueue additions
      }
      //finish visiting this nodepriorityQueue.size();
    }
    //end while loop

    //create correctPath
    buildCorrectPath();

//    displayPath(correctPath); //TODO: testing line
//    displayGraph(visitedList); //TODO: testing line
    return correctPath;
  }


  private void buildCorrectPath() {
    int index = 0;
    int[] currentEdge = visitedList.get(0);
    correctPath[index++] = currentEdge[getEdgeNode];
    while (currentEdge[getEdgeNode] != 1) {
      currentEdge = visitedList.get(currentEdge[getEdgeNode]);
      correctPath[index++] = currentEdge[getEdgeNode];
    }
    index--; //index now holds the last spot of valid data.
    for (int i = index; i > (index/2); i--){
      int temp = correctPath[index-i];
      correctPath[index-i] = correctPath[i];
      correctPath[i] = temp;
    }
  }

  private void addEdgesToPriorityQueue(int numEdges, int currentNodeNum) {
    int[][] currentNode = nodes.get(currentNodeNum);
    for (int edge = 0; edge < numEdges; edge++) {
      int[] currentEdge = currentNode[edge];
      if (priorityQueue.isEmpty() || (currentEdge[getEdgeCost] < priorityQueue.getFirst()[getPathCost])) {
        priorityQueue.addFirst(new int[] {currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
      } else {
        boolean addedToQueue = false;
        //cycle through until we find correct spot
        //because it wasn't the first spot, start at 1
        int queueSize = priorityQueue.size();
        for (int idx = 1; idx < queueSize; idx++) {
          if (currentEdge[getEdgeCost] < priorityQueue.get(idx)[getPathCost]) {
            priorityQueue.add(idx, new int[] {currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
            addedToQueue = true;
            idx = queueSize; //functions as a break. prevents doubling.
          }
        }
        if (!addedToQueue) {
          priorityQueue.add(queueSize, new int[]{currentNodeNum, currentEdge[getEdgeNode], currentEdge[getEdgeCost]});
        }
      }
    }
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
