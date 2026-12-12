import java.util.Scanner;

public class Game {

  public static final String ANSI_RED = "\u001B[31m";
  public static final String ANSI_RESET = "\u001B[37m";
  private int[] playerPosition;
  private int[][] correctPath;
  private int[][] gameGrid;
  private int numLives = 3; //arbitrary default 3 lives
  private boolean atEnd = false;
  private int[] endPosition;
  private int numMoves;
  private Scanner userInput;

  public Game(int[][] gameGrid) {
    if (gameGrid != null) {
      this.gameGrid = gameGrid.clone();
      for (int i = 0; i < gameGrid.length; i++) { //deep copy
        this.gameGrid[i] = gameGrid[i].clone();
      }
    } else {
      System.out.println("Can't play Pathfinding on a null matrix!");
    }
  }

  public void play() {
    if (gameGrid.length == 1 && gameGrid[0].length == 1) {
      System.out.println("start = end. You've made it through the path by being here!");
    } else {
      //set up
      numMoves = 0;
      int[] startPosition = {0, 0};
      playerPosition = startPosition;
      PathFinder pathFinder = new PathFinder(gameGrid);
      correctPath = pathFinder.findCorrectPath(startPosition);
      int endX = gameGrid.length - 1;
      int endY = gameGrid[0].length - 1;
      endPosition = new int[]{endX, endY};
      userInput = new Scanner(System.in);

      //game start
      System.out.println("Welcome to Pathfinding!\nTry to navigate through the shortest path with 3 lives!\n");
      while (numLives > 0 && !atEnd) {
        //run game
        //game needs to start at position, but position shouldn't be an input... another class...?
        atEnd = runGame(gameGrid, playerPosition);
      }
      if (!(numLives > 0)) {
        System.out.println("You ran out of lives! Try again?");
        userInput.close();
      } else if (atEnd) {
        System.out.println("You made it on the shortest path! Congratulations!");
        userInput.close();
      } else { //consider throwing an actual error(ends program) and catching it here.
        System.out.println("Error - Undefined behavior: still have lives and not at end of matrix");
        userInput.close();
      }
    }
  }

  //runGame should update a larger shared variable, which can be fed back in for when it is called again
  //prompts user to make a down or right move
  //updates current position
  //returns if we're at the end of the game
  private boolean runGame(int[][] gameGrid, int[] curPosition) {
    displayGrid(gameGrid, curPosition);
    System.out.println("Traverse the grid! Move down or right, WASD\n");
//    char moveDirection = userInput.next().charAt(0);
//    while (moveDirection != 'd' &&  moveDirection != 's'){
//      System.out.println("[Invalid input]\nUse WASD (s or d) to move down or right.\n");
//      moveDirection = userInput.next().charAt(0);
//      // thanks to https://stackoverflow.com/questions/13942701/take-a-char-input-from-the-scanner
//      // for helping me find how to grab a character using Scanner
//    }
//    String moveDirection = "";
//    System.out.println("current input:\t" + moveDirection);
    String moveDirection = userInput.next();
    while (!(moveDirection.equals("d")) && !(moveDirection.equals("s"))){
      System.out.println("[Invalid input]\nUse WASD (s or d) to move down or right.\n");
      moveDirection = userInput.next();
    }
    //TODO: debugging
//    System.out.println("you input:\t" + moveDirection);
    displayGrid(correctPath, new int[] {0, 0});

//    userInput.next(); //this should clear out excess items?
    int x = curPosition[0];
    int y = curPosition[1];

    //if we went down, change curPosition x+1
    //also, check that we're not escaping the grid
    if (moveDirection.equals("s")) {
      if (correctPath[numMoves + 1][0] == (x + 1) && correctPath[numMoves + 1][1] == y) {
        curPosition[0]++;
        numMoves++;
      } else {
        numLives--;
        System.out.println("Incorrect move! That's not the shortest path");
      }
    }

    //if we went right, change curPosition y+1
    //also, check that we're not escaping the grid
    else if (moveDirection.equals("d")) {
      if (correctPath[numMoves + 1][0] == x && correctPath[numMoves + 1][1] == (y + 1)) {
        curPosition[1]++;
        numMoves++;
      } else {
        numLives--;
        System.out.println(ANSI_RED + "\nIncorrect move! That's not the shortest path.\n\n" + ANSI_RESET);
      }
    }

    //TODO: debugging
    System.out.println("Displaying goal x: " + endPosition[0]);
    System.out.println("Displaying goal y: " + endPosition[1]);
    System.out.println("Displaying current x: " + curPosition[0]);
    System.out.println("Displaying current y: " + curPosition[1]);
    if (endPosition[0] == curPosition[0] && endPosition[1] == curPosition[1]) { //can I do .equals? or not good enough?
      return true;
    } else {
      return false;
    }
  }

  private void displayGrid(int[][] input, int[] curPosition) {
    int height = input.length;
    int width;
    for (int i = 0; i < height; i++) {
      System.out.print("| ");
      width = input[i].length;
      for (int j = 0; j < width; j++) {
        if (curPosition[0] == i && curPosition[1] == j) {
          System.out.print(ANSI_RED + " " + input[i][j] + " " + ANSI_RESET);
          //thanks to https://www.geeksforgeeks.org/java/how-to-print-colored-text-in-java-console/
          // for colors
        } else {
          System.out.print(" " + input[i][j] + " ");
        }
      }
      System.out.println(" |");
    }
  }
}