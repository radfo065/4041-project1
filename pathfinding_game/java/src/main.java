import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Scanner;

public class main {

  public static void main(String[] argena) {

    Dictionary<Integer, int[][]> testNodes1 = new Hashtable<>();
    //https://www.geeksforgeeks.org/java/java-util-dictionary-class-java/
    // says it's a hashtable and must be instantiated as thus
    //order: (key=this node), (from node), (cost)
    testNodes1.put(1, new int[][] {{2, 6}, {3, 2}});
    testNodes1.put(2, new int[][] {{1, 6}, {0, 5}});
    testNodes1.put(3, new int[][] {{1, 2}, {0, 3}});
    testNodes1.put(0, new int[][] {{2, 5}, {3, 3}});
//    int[] expect  = {1, 3, 0, 0}; //extra zero because of initialization

    Dictionary<Integer, int[][]> testNodes1A = new Hashtable<>(); //directed graph
    //order: (key=this node), (from node), (cost)
    testNodes1A.put(1, new int[][] {{2, 6}, {3, 2}});
    testNodes1A.put(2, new int[][] {{0, 5}});
    testNodes1A.put(3, new int[][] {{0, 3}});
    testNodes1A.put(0, new int[][] {});
//    int[] expect  = {1, 3, 0, 0};

    Dictionary<Integer, int[][]> testNodes2 = new Hashtable<>();
    //order: (key=this node), (from node), (cost)
    testNodes2.put(1, new int[][] {{2, 5}, {3, 0}});
    testNodes2.put(2, new int[][] {{1, 5}, {0, 2}});
    testNodes2.put(3, new int[][] {{1, 0}, {0, 10}});
    testNodes2.put(0, new int[][] {{2, 2}, {3, 10}});
//    int[] expect  = {1, 2, 0, 0};

    Dictionary<Integer, int[][]> testNodes3 = new Hashtable<>();
    //order: (key=this node), (from node), (cost)
    testNodes3.put(1, new int[][] {{2, 5}, {3, 0}});
    testNodes3.put(2, new int[][] {{1, 5}, {3, 1}, {0, 2}});
    testNodes3.put(3, new int[][] {{1, 0}, {2, 1}, {0, 10}});
    testNodes3.put(0, new int[][] {{2, 2}, {3, 10}});
//    int[] expect  = {1, 3, 2, 0};

    Dictionary<Integer, int[][]> testNodes4 = new Hashtable<>();
    //order: (key=this node), (from node), (cost)
    testNodes4.put(1, new int[][] {{2, 8}, {4, 2}});
    testNodes4.put(2, new int[][] {{1, 8}, {6, 2}});
    testNodes4.put(3, new int[][] {{4, 1}, {5, 4}, {6, 3}});
    testNodes4.put(4, new int[][] {{1, 2}, {3, 1}, {6, 5}});
    testNodes4.put(5, new int[][] {{3, 4}, {0, 7}});
    testNodes4.put(6, new int[][] {{2, 2}, {3, 3}, {4, 5}, {0, 4}});
    testNodes4.put(0, new int[][] {{5, 7}, {6, 4}});
//    int[] expect  = {1, 4, 3, 6, 0, 0, 0};

    Dictionary<Integer, int[][]> testNodes5 = new Hashtable<>(); //directed graph
    //order: (key=this node), (from node), (cost)
    testNodes5.put(1, new int[][] {{2, 5}, {3, 2}});
    testNodes5.put(2, new int[][] {{3, 1}, {4, 4}});
    testNodes5.put(3, new int[][] {{5, 2}});
    testNodes5.put(4, new int[][] {{0, 3}});
    testNodes5.put(5, new int[][] {{4, 7}, {0, 9}});
    testNodes5.put(0, new int[][] {});
//    int[] expect  = {1, 4, 3, 6, 0, 0, 0};

    int[][] testArray1 = {{-1, 6, 2, -1}, //if we illustrated it as a matrix.
                          {6, -1, -1, 5}, //-1 for no connection.
                          {2, -1, -1, 3},
                          {-1, 5, 3, -1}}; //Dijkstra only runs on positive arrays
//    int[] expected = {1, 3, 0, 0}; //extra zero because of initialization

    int[][] testArray2 = {{1, 1, 3, 2},
                          {2, 3, 2, 1},
                          {1, 1, 2, 1},
                          {2, 3, 2, 1}};
//    int[][] expected = {{9, 9, 8, 5},
//                        {8, 8, 5, 3},
//                        {6, 5, 4, 2},
//                        {8, 6, 3, 1}};
    int[][] testArray3 = {{1, 1, 3, 2, 6, 1, 2},
                          {5, 4, 3, 2, 8, 5, 8},
                          {7, 1, 2, 2, 3, 4, 2},
                          {3, 2, 3, 2, 1, 3, 2},
                          {2, 5, 3, 2, 9, 1, 4},
                          {7, 3, 4, 4, 6, 3, 5},
                          {1, 9, 3, 2, 6, 9, 0}};

    Scanner userInput = new Scanner(System.in);
    System.out.println("Would you like to play Pathfinding? Select Version:\n" +
        "\tMatrix Pathfinding: 'm'\n\tGraph Pathfinding: 'g'");
    String choice = userInput.next();
    while (!(choice.equals("m")) && !(choice.equals("g"))){
      System.out.println("[Invalid input]\nChoose 'm', or 'g'\n");
      choice = userInput.next();
    }
    if (choice.equals("m")) {
      System.out.println("MATRIX PATHFINDING:\n\nPick a difficulty!\n\t" +
          "'e' - Easy;\n\t'm' - Medium\n\t'h' - Hard");
      choice = userInput.next();
      while (!(choice.equals("e")) && !(choice.equals("m")) && !(choice.equals("h"))) {
        System.out.println("[Invalid input]\nChoose 'e', 'm', or 'h'\n");
        choice = userInput.next();
      }
      if (choice.equals("e")) {
        Project1Game pathfindingGame = new Project1Game(testArray1);
        pathfindingGame.play();
        userInput.close();
      } else if (choice.equals("m")) {
        Project1Game pathfindingGame = new Project1Game(testArray2);
        pathfindingGame.play();
        userInput.close();
      } else {
        Project1Game pathfindingGame = new Project1Game(testArray3);
        pathfindingGame.play();
        userInput.close();
      }
    }
    else {
      System.out.println("GRAPH PATHFINDING:\n\nPick a difficulty!\n\t" +
          "'e' - Easy;\n\t'm' - Medium\n\t'h' - Hard");
      choice = userInput.next();
      while (!(choice.equals("e")) && !(choice.equals("m")) && !(choice.equals("h"))) {
        System.out.println("[Invalid input]\nChoose 'e', 'm', or 'h'\n");
        choice = userInput.next();
      }
      if (choice.equals("e")) {
        Project2Game pathfindingGame = new Project2Game(testNodes2);
        pathfindingGame.play();
        userInput.close();
      } else if (choice.equals("m")) {
        Project2Game pathfindingGame = new Project2Game(testNodes5);
        pathfindingGame.play();
        userInput.close();
      } else {
        Project2Game pathfindingGame = new Project2Game(testNodes4);
        pathfindingGame.play();
        userInput.close();
      }
    }
  }

}
//thanks to W3Schools for continued useful information on Java code
//thank you to Oracle for maintaining documentation on Java code