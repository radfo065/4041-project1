public class game {

  private int[] playerPosition;
  private int[][] correctPath;

  public void play(int[][] gameGrid) {
    displayGrid(gameGrid);
    int[] startPosition = {0, 0};
    int initialPathCost = 0;
    if (gameGrid != null) {
      correctPath = pathFinder.findCorrectPath(initialPathCost, startPosition, gameGrid);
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
}