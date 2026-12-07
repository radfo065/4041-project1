import static java.lang.Math.min;

public class main {

  private int[] playerPosition;
  private int[][] correctPath;

  public static void main(String[] argena) {
    int[][] testArray = {{1, 2, 3}, {1, 2, 1}, {4, 4, 3}};
    playGame(testArray);
  }

  private void playGame(int[][] gameGrid) {
    displayGrid(gameGrid);
    int[] startPosition = {0, 0};
    int initialPathCost = 0;
    if (gameGrid != null) {
      correctPath = findCorrectPath(initialPathCost, startPosition, gameGrid);
    }
  }

  private void displayGrid(int[][] input) {
    int height = input.length;
    int width;
    for (int i = 0; i < height; i++) {
      System.out.print("| ");
      width = input[i].length;
      for (int j = 0; j < width; j++) {
        System.out.print(" " + input[i][j] + " ");
      }
      System.out.println(" |");
    }
  }

  //Meant to be run on rectangular matrices
  private int[][] findCorrectPath(int pathCost, int[] currentPosition, int[][] valueGrid) {
    int height = valueGrid.length;
    int width = valueGrid[0].length;
    int[][] correctPath = new int[height*width][2]; //maximum path, 2 for coordinate pairs
    //Goal: find min path based on pathCost.
    //Goal: only add paths to final answer if relevant.
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height && y == width) {
      return correctPath;
    } else {
      int costHere = valueGrid[x][y];
      int currentPathCost = pathCost + costHere;
      int[] goRight = {x+1, y};
      int[] goDown = {x, y+1};
      return (min(findCorrectPath(currentPathCost, goRight, valueGrid),
          findCorrectPath(currentPathCost, goDown, valueGrid)));
    }
  }

}