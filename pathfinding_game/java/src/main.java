public class main {
  public static void main(String[] argena) {
    int[][] testArray = {{1, 2, 3}, {1, 2, 1}, {4, 4, 3}};
//    System.out.println(testArray);
    displayGrid(testArray);
  }

  private static void displayGrid(int[][] input) {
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