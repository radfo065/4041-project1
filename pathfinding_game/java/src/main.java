public class main {

  public static void main(String[] argena) {
    int[][] testArray = {{1, 2, 3},
                         {1, 2, 1},
                         {4, 4, 3}};
//    int[][] expect2 = {{8, 8, 7},
//                       {7, 6, 4},
//                      {11, 7, 3}};
//    int[][] expect =  {{1, 3, 6},
//                       {2, 4, 5},
//                       {6, 8, 8}};
    int[][] testArray2 = {{1, 1, 3, 2},
                          {2, 3, 2, 1},
                          {1, 1, 2, 1},
                          {2, 3, 2, 1}};
//    int[][] expected = {{9, 9, 8, 5},
//                        {8, 8, 5, 3},
//                        {6, 5, 4, 2},
//                        {8, 6, 3, 1}};
    Game pathfindingGame = new Game(testArray2);
    pathfindingGame.play();
//    playGame(testArray);
  }

}
//thanks to w3schools for continued useful information on Java code