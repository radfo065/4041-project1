public class Game {

  private int[] playerPosition;
  private int[][] correctPath;
  private int[][] gameGrid;
  private int numLives = 3; //arbitrary default 3 lives
  private boolean atEnd = false;
  int[] endPosition;

  public Game(int[][] gameGrid) {
    if (gameGrid != null) {
      this.gameGrid = gameGrid;
    } else {
      System.out.println("Can't play Pathfinding on a null matrix!");
    }
  }

  public void play() {
    if (gameGrid != null) {
      if (gameGrid.length == 1 && gameGrid[0].length == 1) {
        System.out.println("start = end. You've made it through the path by being here!");
      }
      System.out.println("Welcome to Pathfinding!\nTry to navigate through the shortest path with 3 lives!\n");
      int[] startPosition = {0, 0};
      playerPosition = startPosition;
      pathFinder pathFinder = new pathFinder(gameGrid);
      correctPath = pathFinder.findCorrectPath(startPosition);
      int endX = gameGrid.length;
      int endY = gameGrid[0].length;
      endPosition = new int[] {endX, endY};
      while (numLives > 0 && !atEnd) {
        //run game
        //game needs to start at position, but position shouldn't be an input... another class...?
        atEnd = runGame(gameGrid, startPosition);
      }
      if (!(numLives > 0)) {
        System.out.println("You ran out of lives! Try again?");
      } else if (atEnd) {
        System.out.println("You made it on the shortest path! Congratulations!");
      } else { //consider throwing an actual error(ends program) and catching it here.
        System.out.println("Error - Undefined behavior: still have lives and not at end of matrix");
      }
    } else {
      System.out.println("Can't play Pathfinding on a null matrix!");
    }
  }

  //runGame should update a larger shared variable, which can be fed back in for when it is called again
  //prompts user to make a down or right move
  //updates current position
  //returns if we're at the end of the game
  private boolean runGame(int[][] gameGrid, int[] curPosition) {
    displayGrid(gameGrid);

    if (curPosition[0] == endPosition[0] && curPosition[1] == endPosition[1]) { //can I do .equals? or not good enough?
      return true;
    }
    return false;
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