import static java.lang.Math.min;

public class PathFinder {
  private int[][] correctPath;
  private int[][] inputGrid;
  private int[][] valueGrid;
  private int height;
  private int width;

  public PathFinder(int[][] inputGrid) {
    this.inputGrid = inputGrid;
    this.valueGrid = inputGrid.clone();
    for (int i = 0; i < inputGrid.length; i++) { //deep copy
      this.inputGrid[i] = inputGrid[i].clone();
    }
    this.height = inputGrid.length;
    this.width = inputGrid[0].length;
  }

  //Meant to be run on rectangular matrices,
  // assumes start position is (0,9)
  // to navigate from upper left corner (0,0) to lower right corner,
  // down and right moves only
  public int[][] findCorrectPath(int[] startPosition) {
    correctPath = new int[height + width][2]; //maximum path, 2 for coordinate pairs
    //Goal: find min path based on pathCost.
    //TODO: make good findMinPath
//    findMinPath(0, startPosition); //has now updated valueGrid variable.
//    findMinPath2(startPosition); //has now updated valueGrid variable.
//    findMinPath3(new int[] {(height - 1), (width - 1)}); //updates valueGrid variable.
    findMinPath4(startPosition); //updates valueGrid variable.

    //Goal: only add paths to final answer if relevant.
    //TODO: debug
    System.out.println("\n====printing final valueGrid====");
    displayGrid(valueGrid);

    int x = startPosition[0];
    int y = startPosition[1];
    int index = 0; //location in correctPath to put this part of the path.
    //first step performed before the loop:
    correctPath[index][0] = x;
    correctPath[index][1] = y; //these should make [0,0]
    index++;
    while (x < (height - 1) && y < (width - 1)) {
      //add to list: look up and left, and choose better number.
      if (valueGrid[x+1][y] < valueGrid[x][y+1]) {
        //add bottom, move position down
        x++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      } else {
        //add right
        y++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    //determine if we need to make a beeline along the edges
    if (x == (height - 1)) {
      while(y < (width - 1)) {
        y++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    else if (y == (width - 1)) {
      while(x < (height - 1)) {
        x++;
        correctPath[index][0] = x;
        correctPath[index][1] = y;
        index++;
      }
    }
    correctPath[index][0] = (height - 1);
    correctPath[index][1] = (width - 1);

    return correctPath;
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath(int pathCost, int[] currentPosition) {
    int x = currentPosition[0];
    int y = currentPosition[1];
    if (x == height || y == width) {
      return Integer.MAX_VALUE;
    } //prevent out of bounds.
    if (x == (height - 1) && y == (width - 1)) {
      return pathCost;
    } else {
      int costHere = inputGrid[x][y]; //grabbing from the original matrix
      int currentPathCost = pathCost + costHere;
      valueGrid[x][y] = currentPathCost;
      int[] goRight = {x, y + 1};
      int[] goDown = {x + 1, y};
      System.out.println("====printing valueGrid====");
      displayGrid(valueGrid);
      System.out.println("====printed  valueGrid====");
      return ( min( findMinPath( currentPathCost, goRight), findMinPath(currentPathCost, goDown ) ) );
    }
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath2(int[] currentPosition) {
    //pull x and y from given position
    int x = currentPosition[0];
    int y = currentPosition[1];
    //if we're reaching outside of the border, do not use this value. Please.
    if (x == height) {
      return inputGrid[x-1][y];
    } else if (y == width) {
      return inputGrid[x][y-1];
    } else {
      int costHere = inputGrid[x][y]; //grabbing from the original matrix
      //shortcut names for movement directions
      int[] goRight = {x, y + 1};
      int[] goDown = {x + 1, y};
      //TODO: debug
//      System.out.println("====printing valueGrid====");
//      displayGrid(valueGrid);
//      System.out.println("====printed  valueGrid====");
      valueGrid[x][y] =  ( min( costHere + findMinPath2(goRight),
                                costHere + findMinPath2(goDown ) ) );

      //TODO: debug
      System.out.println("====printing valueGrid here====");
      System.out.println("\tx is: " + x + "\t y is: " + y);
      System.out.println("\tvalue here is: " + valueGrid[x][y]);
      return valueGrid[x][y];
    }
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath3(int[] currentPosition) {
    //pull x and y from given position
    int x = currentPosition[0];
    int y = currentPosition[1];
    int costHere = inputGrid[x][y]; //grabbing from the original matrix
    //shortcut names for movement directions
    int[] goLeft = {x, y - 1};
    int[] goUp = {x - 1, y};
    //TODO: debug

//      System.out.println("====printing valueGrid====");
//      displayGrid(valueGrid);
//      System.out.println("====printed  valueGrid====");
    if (goLeft[1] < 0) {
      valueGrid[x][y] =  (costHere + findMinPath3(goUp));
    }
    else if (goUp[0] < 0) {
      valueGrid[x][y] = (costHere + findMinPath3(goLeft));
    } //else:
    valueGrid[x][y] =  ( min( costHere + findMinPath3(goLeft),
                              costHere + findMinPath3(goUp  ) ) );

    //TODO: debug
    System.out.println("====printing valueGrid here====");
    System.out.println("\tx is: " + x + "\t y is: " + y);
    System.out.println("\tvalue here is: " + valueGrid[x][y]);
    return valueGrid[x][y];
  }

  //Assume we start in top left (0,0), and work to bottom right (row x, column y)
  public int findMinPath4(int[] currentPosition) {
    //pull x and y from given position
    int x = currentPosition[0];
    int y = currentPosition[1];
    int costHere = inputGrid[x][y]; //grabbing from the original matrix
    //shortcut names for movement directions
    int[] goRight = {x, y + 1};
    int[] goDown = {x + 1, y};
    //TODO: debug

//      System.out.println("====printing valueGrid====");
//      displayGrid(valueGrid);
//      System.out.println("====printed  valueGrid====");
    if (goRight[1] == height && goDown[0]  == width) {
      valueGrid[x][y] = costHere;
    } else if (goDown[0]  == width) {
      valueGrid[x][y] = (costHere + findMinPath4(goRight));
    } else if (goRight[1] == height) {
      valueGrid[x][y] = (costHere + findMinPath4(goDown));
    }//else:
    valueGrid[x][y] =  ( min( costHere + findMinPath4(goRight),
                              costHere + findMinPath4(goDown  ) ) );

    //TODO: debug
    System.out.println("====printing valueGrid here====");
    System.out.println("\tx is: " + x + "\t y is: " + y);
    System.out.println("\tvalue here is: " + valueGrid[x][y]);
    return valueGrid[x][y];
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
