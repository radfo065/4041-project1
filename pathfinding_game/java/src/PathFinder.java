import static java.lang.Math.min;

public class PathFinder {
  private int[][] correctPath;
  private int[][] inputGrid;
  private int[][] valueGrid;
  private int height;
  private int width;

  public PathFinder(int[][] inputGrid) {
    this.inputGrid = inputGrid;
    this.valueGrid = inputGrid.clone();
    this.height = inputGrid.length;
    this.width = inputGrid[0].length;
  }

  //Meant to be run on rectangular matrices, to navigate from upper left corner (0,0) to lower right corner
  public int[][] findCorrectPath(int[] startPosition) {
    int[][] correctPath = new int[height * width][2]; //maximum path, 2 for coordinate pairs
    //Goal: find min path based on pathCost.
    findMinPath(0, startPosition); //has now updated valueGrid variable.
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
        //add right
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
  public int findMinPath(int pathCost, int[] currentPosition) {
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height || y == width) {
      return Integer.MAX_VALUE;
    } //prevent out of bounds.
    if (x == (height - 1) && y == (width - 1)) {
      return pathCost;
    } else {
      int costHere = inputGrid[x][y];
      int currentPathCost = pathCost + costHere;
      valueGrid[x][y] = currentPathCost;
      int[] goRight = {x + 1, y};
      int[] goDown = {x, y + 1};
      return ( min( findMinPath( currentPathCost, goRight), findMinPath(currentPathCost, goDown ) ) );
    }
  }
}
