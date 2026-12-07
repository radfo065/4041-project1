public class main {
  public static void main(String[] argena) {
    int[][] testArray = {{1, 2, 3}, {1, 2, 1}, {4, 4, 3}};
    System.out.println(testArray);
  }

  private void displayGrid(int[][] input) {
    int height = input.length;
    int width;
    for (int i = 0; i < height; i++) {
      width = input[height].length;
      for (int j = 0; j < width; j++) {
        //print grid
      }
    }
  }
}