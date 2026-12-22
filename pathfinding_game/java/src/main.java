import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Scanner;

public class main {

  public static void main(String[] argena) {

    Dictionary<Integer, int[][]> testNodes = new Hashtable<>();
    //https://www.geeksforgeeks.org/java/java-util-dictionary-class-java/
    // says it's a hashtable and must be instantiated as thus
    //order: (key=this node), (from node), (cost)
    testNodes.put(1, new int[][] {{2, 6}, {3, 2}});
    testNodes.put(2, new int[][] {{1, 6}, {0, 5}});
    testNodes.put(3, new int[][] {{1, 2}, {0, 3}});
    testNodes.put(0, new int[][] {{2, 5}, {3, 3}});
//    int[] expect  = {1, 3, 0, 0}; //extra zero because of initialization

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
//    Scanner userInput = new Scanner(System.in);
//    System.out.println("Pick a difficulty!\n\t'e' - Easy;\n\t'm' - Medium\n\t'h' - Hard");
//    String choice = userInput.next();
//    while (!(choice.equals("e")) && !(choice.equals("m")) && !(choice.equals("h"))){
//      System.out.println("[Invalid input]\nChoose 'e', 'm', or 'h'\n");
//      choice = userInput.next();
//    }
//    if (choice.equals("e")) {
//      Game pathfindingGame = new Game(testArray1);
//      pathfindingGame.play();
//      userInput.close();
//    } else if (choice.equals("m")) {
//      Game pathfindingGame = new Game(testArray2);
//      pathfindingGame.play();
//      userInput.close();
//    } else {
//      Game pathfindingGame = new Game(testArray3);
//      pathfindingGame.play();
//      userInput.close();
//    }
    DijkstraPathFinder testPathFinder = new DijkstraPathFinder(testNodes);
//    testPathFinder.displayGraph(testNodes);
    testPathFinder.findCorrectPath();
  }

}
//thanks to w3schools for continued useful information on Java code