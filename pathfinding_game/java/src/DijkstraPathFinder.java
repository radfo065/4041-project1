import java.util.Dictionary;
import java.util.LinkedList;

import static java.lang.Math.min;

public class DijkstraPathFinder {

//  private LinkedList<String[]> correctPath;
  private int[] correctPath;
  private Dictionary<Integer, int[][]> nodes; //several paths to a single node, with different costs
  private int numNodes;
  private Dictionary<Integer, int[]> visitedList; //not present when unvisited
  private LinkedList<int[]> priorityQueue;

  public DijkstraPathFinder(Dictionary<Integer, int[][]> nodes) {
    this.nodes = nodes;
    numNodes = nodes.size();
    correctPath = new int[numNodes]; //max path size
  }

//  public DijkstraPathFinder(int[][] nodes) {
//    for (int key : nodes)
//    this.nodes = nodes;
//    numNodes = nodes.length;
//    correctPath = new int[numNodes]; //max path size
//  }

  // Meant to be run on weighted graphs
  // assumes start position is 1
  // to navigate from start node 1 to end node 0
  public int[] findCorrectPath() {
    //start at node 1, selecting cheapest
    int currentNodeNum = 1;
    int getNode = 0; //the index to get the node from our edges
    int getCost = 1; //the index to get the cost from our edges
    //note that node structure is edge#(from), (to, cost)
    int[][] currentNode;
    int numEdges;
    int[] currentEdge = {1, 0};
    int prevNodeNum = -1; //from "nowhere"
    boolean thisNodeVisited;

    //node 1, from nowhere, no cost.
    visitedList.put(currentNodeNum, new int[] {prevNodeNum, currentEdge[getCost]});
    thisNodeVisited = true;
    currentNode = nodes.get(currentNodeNum);
    numEdges = currentNode.length;
    //if there are no outgoing edges from here, abort mission (start node should have connections)
    priorityQueue.addFirst(currentNode[0]); //add the first edge to the queue
    //add the rest of the edges to the queue

    for (int edge = 1; edge < numEdges; edge++) {
      //note that node structure is edge#, (to, cost)
      if (currentNode[edge][getCost] < priorityQueue.getFirst()[getCost]) {
        priorityQueue.addFirst(currentNode[edge]);
      } else {
        //cycle through until we find correct spot
        //because it wasn't the first spot, start at 1
        for (int index = 1; index < priorityQueue.size(); index++) {
          if (currentNode[edge][getCost] < priorityQueue.get(index)[getCost]) {
            priorityQueue.add(index, currentNode[edge]);
          }
        }
      }
    }

    while (visitedList.get(0) == null) { //while we haven't reached the end node
      //TODO: make sure we don't revisit the same node.
      //consider: peek to check next node, pop (discard) until new node or no more queue
      //consider: pop (retrieve and overwrite) until new node or no more queue
      //repeat above process, now using the priority queue
      while (thisNodeVisited && !priorityQueue.isEmpty()) {
        currentEdge = priorityQueue.pop(); //is there a difference between "pop" and "remove"?
        prevNodeNum = currentNodeNum;
        currentNodeNum = currentEdge[getNode];
        currentNode = nodes.get(currentNodeNum);
        thisNodeVisited = (visitedList.get(currentEdge[getNode]) != null);
      }
      //exits: haven't visited this node, and/or pQ is empty

      if (priorityQueue.isEmpty() && thisNodeVisited) {
        return new int[] {-1, -1, -1}; //failed to find a path.
      }

      else {
        //say we've visited (this node, (from previous, its cost.))
        visitedList.put(currentNodeNum, new int[]{prevNodeNum, currentEdge[getCost]});
        thisNodeVisited = true;

        numEdges = currentNode.length;
        //add current path cost to outgoing nodes
        for (int index = 0; index < numEdges; index++) {
          currentNode[index][getCost] += currentEdge[getCost];
        }

        for (int edge = 0; edge < numEdges; edge++) {
          if (currentNode[edge][getCost] < priorityQueue.getFirst()[getCost]) {
            priorityQueue.addFirst(currentNode[edge]);
          } else {
            //cycle through until we find correct spot
            //because it wasn't the first spot, start at 1
            for (int index = 1; index < priorityQueue.size(); index++) {
              if (currentNode[edge][getCost] < priorityQueue.get(index)[getCost]) {
                priorityQueue.add(index, currentNode[edge]);
              }
            }
          }
        } //end priorityQueue additions
      }
    } //end while loop
    return correctPath;
  }

  public int[][] findCorrectPath(int[] startPosition) {
    //Goal: find min path based on pathCost.
    findMinPath(startPosition); //updates valueGrid variable.

    //Goal: only add paths to final answer if relevant.
    int x = startPosition[0];
    int y = startPosition[1];
    int index = 0; //location in correctPath to put this part of the path.

    //first step performed before the loop:
    correctPath[index][0] = x;
    correctPath[index][1] = y; //these should make [0,0]
    index++;

    while (x < (height - 1) && y < (width - 1)) {
      //add to list: look up and left, and choose better number.
      if (valueGrid[x+1][y] < valueGrid[x][y+1]) {
        //add bottom, move position down
        x++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      } else {
        //add right, move position right
        y++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    //determine if we need to make a beeline along the edges
    if (x == (height - 1)) {
      while(y < (width - 1)) {
        y++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    else if (y == (width - 1)) {
      while(x < (height - 1)) {
        x++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    correctPath[index][0] = (height - 1);
    correctPath[index][1] = (width - 1);

    return correctPath;
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath(int[] currentPosition) {
    //pull x and y from given position
    int x = currentPosition[0];
    int y = currentPosition[1];
    int costHere = inputGrid[x][y]; //grabbing from the original matrix
    //shortcut names for movement directions
    int[] goRight = {x, y + 1};
    int[] goDown = {x + 1, y};

    if (goRight[1] == height && goDown[0]  == width) {
      valueGrid[x][y] = costHere;
    } else if (goDown[0]  == width) {
      valueGrid[x][y] = (costHere + findMinPath(goRight));
    } else if (goRight[1] == height) {
      valueGrid[x][y] = (costHere + findMinPath(goDown));
    } else {
      valueGrid[x][y] = (min(costHere + findMinPath(goRight),
          costHere + findMinPath(goDown)));
    }

    return valueGrid[x][y];
  }

  //vestigial for testing purposes.
//  private void displayGrid(int[][] input) {
//    int height = input.length;
//    int width;
//    for (int i = 0; i < height; i++) {
//      System.out.print("| ");
//      width = input[i].length;
//      for (int j = 0; j < width; j++) {
//        System.out.print(" " + input[i][j] + " ");
//      }
//      System.out.println(" |");
//    }
//  }

}
