import static java.lang.Math.min;

public class pathFinder {
  private int[][] correctPath;
  private int[][] valueGrid;
  private int height;
  private int width;

  public pathFinder(int[][] inputGrid) {
    this.valueGrid = inputGrid.clone();
    this.height = inputGrid.length;
    this.width = inputGrid[0].length;
  }

  //Meant to be run on rectangular matrices
  public int[][] findCorrectPath(int pathCost, int[] currentPosition, int[][] valueGrid) {
    int[][] correctPath = new int[height * width][2]; //maximum path, 2 for coordinate pairs
    //Goal: find min path based on pathCost.
    //Goal: only add paths to final answer if relevant.
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height && y == width) {
      return correctPath;
    } else {
      int costHere = valueGrid[x][y];
      int currentPathCost = pathCost + costHere;
      int[] goRight = {x + 1, y};
      int[] goDown = {x, y + 1};
      return (min(findCorrectPath(currentPathCost, goRight, valueGrid),
          findCorrectPath(currentPathCost, goDown, valueGrid)));
    }
  }

  public int findMinPath(int pathCost, int[] currentPosition, int[][] valueGrid) {
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height && y == width) {
      return pathCost;
    } else {
      int costHere = valueGrid[x][y];
      int currentPathCost = pathCost + costHere;
      int[] goRight = {x + 1, y};
      int[] goDown = {x, y + 1};
      return (min(findMinPath(currentPathCost, goRight, valueGrid),
          findMinPath(currentPathCost, goDown, valueGrid)));
    }
  }
}
