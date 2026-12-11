public class main {

  public static void main(String[] argena) {
    int[][] testArray = {{1, 2, 3},
                         {1, 2, 1},
                         {4, 4, 3}};
//    int[][] expect =  {{1, 3, 6},
//                       {2, 4, 5},
//                       {6, 8, 8}};
    Game pathfindingGame = new Game(testArray);
    pathfindingGame.play();
//    playGame(testArray);
  }

}
//thanks to w3schools for continued useful information on Java code