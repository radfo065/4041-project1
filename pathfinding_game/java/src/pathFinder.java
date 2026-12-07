import static java.lang.Math.min;

public class pathFinder {
  private int[][] correctPath;
  private int[][] inputGrid;
  private int[][] valueGrid;
  private int height;
  private int width;

  public pathFinder(int[][] inputGrid) {
    this.inputGrid = inputGrid;
    this.valueGrid = inputGrid.clone();
    this.height = inputGrid.length;
    this.width = inputGrid[0].length;
  }

  //Meant to be run on rectangular matrices
  public int[][] findCorrectPath(int pathCost, int[] startPosition, int[][] valueGrid) {
    int[][] correctPath = new int[height * width][2]; //maximum path, 2 for coordinate pairs
    //Goal: find min path based on pathCost.
    findMinPath(0, startPosition); //has now updated valueGrid variable.
    //Goal: only add paths to final answer if relevant.
    int index = 0; //location in correctPath to put this part of the path.
    while (x != 0 && y != 0) {
      //add to list: look up and left, and choose better number.
    }
    return correctPath;
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath(int pathCost, int[] currentPosition) {
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height && y == width) {
      return pathCost;
    } else {
      valueGrid[x][y] = pathCost;
      int costHere = inputGrid[x][y];
      int currentPathCost = pathCost + costHere;
      int[] goRight = {x + 1, y};
      int[] goDown = {x, y + 1};
      return ( min( findMinPath( currentPathCost, goRight), findMinPath(currentPathCost, goDown ) ) );
    }
  }
}
