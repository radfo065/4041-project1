import java.util.Dictionary;
import java.util.LinkedList;

import static java.lang.Math.min;

public class DijkstraPathFinder {

//  private LinkedList<String[]> correctPath;
  private int[] correctPath;
  private Dictionary<Integer, int[][]> nodes; //several paths to a single node, with different costs
  private int numNodes;
  private Dictionary<Integer, int[]> visitedList; //-1 for unvisited. or not present when unvisited?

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
