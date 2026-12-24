import java.util.Dictionary;
import java.util.Scanner;


//must be run on square matrices.
public class Project2Game {

  public static final String ANSI_RED = "\u001B[31m";
  public static final String ANSI_YELLOW = "\u001B[33m";
  public static final String ANSI_RESET = "\u001B[37m";
  //thanks to https://www.geeksforgeeks.org/java/how-to-print-colored-text-in-java-console/
  // for console print colors
  private int[] correctPath;
  private int[] playerPath;
  private Dictionary<Integer, int[][]> gameNodes;
  private int numLives = 3; //arbitrary default 3 lives
  private boolean atEnd = false;
  private int numMoves;
  private Scanner userInput;

  public Project2Game(Dictionary<Integer, int[][]> gameNodes) {
    this.gameNodes = gameNodes;
    if (gameNodes == null) {
      System.out.println("Can't play Pathfinding on a null graph!");
    }
  }


  //numMoves tracks which position of the array we should be comparing.
  //player starts at node 1. (This is at index 0 of correctPath)
  //
  public void play() {
    //set up
    numMoves = 0;
    DijkstraPathFinder DijkstraPathFinder = new DijkstraPathFinder(gameNodes);
    correctPath = DijkstraPathFinder.findCorrectPath();
    playerPath = new int[correctPath.length];
    playerPath[0] = 1; //all players start on node 1, the start node.
    userInput = new Scanner(System.in);

    //game start
    System.out.println("Welcome to Pathfinding -- Dijkstra's Version!\n" +
        "Try to navigate through the shortest path from node 1 to node 0 with 3 lives!\n");
    while (numLives > 0 && !atEnd) {
      //run game
      atEnd = runGame();
    }
    if (!(numLives > 0)) {
      System.out.println("You ran out of lives! Try again?");
    } else if (atEnd) {
      System.out.println("You made it on the shortest path! Congratulations!");
    } else { //consider throwing an actual error(ends program) and catching it here.
      System.out.println("Error - Undefined behavior: still have lives and not at end of matrix");
    }
  }

  //runGame should update a larger shared variable, which can be fed back in for when it is called again
  //returns if we're at the end of the game
  private boolean runGame() {
    displayGraph(gameNodes);
    System.out.println("Traverse the graph!\n" +
        "Move to another node based on the available edges listed above!\n");
    int moveDirection = userInput.nextInt();
    //validate the input
    boolean validNode = false;
    int[][] currentNode = gameNodes.get(playerPath[numMoves]);
    int numEdges = currentNode.length;
    int getNextNode = 0;
    for (int i = 0; (i < numEdges && !validNode); i++) {
      validNode = (moveDirection == currentNode[i][getNextNode]);
    }
    while (!validNode){ //while not of the available nodes
      System.out.println("[Invalid input]\nPlease select a node connected to node " +
          playerPath[numMoves] + ".\n");
      moveDirection = userInput.nextInt();
      for (int i = 0; (i < numEdges && !validNode); i++) {
        validNode = (moveDirection == currentNode[i][getNextNode]);
      }
    }

    //check that this is the correct move. If so, update the playerPath
    if (correctPath[numMoves + 1] == moveDirection) {
      playerPath[++numMoves] = moveDirection;
    } else {
      numLives--;
      System.out.println(ANSI_RED + "Incorrect move! That's not the shortest path" + ANSI_RESET);
    }

    System.out.print(ANSI_YELLOW + "Your path so far: " + ANSI_RESET);
    displayPlayerPath(playerPath);
    boolean samePath = true;
    for (int i = 0;  i < correctPath.length; i++) {
      if (playerPath[i] != correctPath[i]) {
        samePath = false;
      }
    }
    return (samePath && (moveDirection == 0));
  }


  //displaying a node graph. I recommend something like this:
  // key1 -> choice2, choice3
  // key2 -> choice1, choice3
  // key3 -> choice1, choice2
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
      if (currentNodeNum == playerPath[numMoves]) {
        System.out.println(ANSI_RED + currentNodeNum + " ->" + ANSI_RESET);
        for (int edge = 0; edge < numEdges; edge++) {
          System.out.println(ANSI_YELLOW + "\tTo node: " + currentNode[edge][getNode] +
              "\tAt cost: " + currentNode[edge][getCost] + ANSI_RESET);
        }
      } else {
        System.out.println(currentNodeNum + " ->");
        for (int edge = 0; edge < numEdges; edge++) {
          System.out.println("\tTo node: " + currentNode[edge][getNode] +
              "\tAt cost: " + currentNode[edge][getCost]);
        }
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

  //for use with playerPath
  private void displayPlayerPath(int[] input) {
    for (int i = 0; i < numMoves; i++) {
      System.out.print(input[i] + " -> ");
    }
    System.out.println(input[numMoves]);
  }

}