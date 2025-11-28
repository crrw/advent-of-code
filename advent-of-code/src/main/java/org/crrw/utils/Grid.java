package org.crrw.utils;

import java.util.List;

public class Grid {

  private Grid(){};

  public static int[][] DIR4 = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  public static int[][] DIR8 = {
    {1, 0}, {-1, 0}, {0, 1}, {0, -1},
    {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
  };

  public static char[][] toCharGrid(List<String> lines) {
    char[][] arr = new char[lines.size()][];

    for (int i=0; i<lines.size(); i++) {
      arr[i] = lines.get(i).toCharArray();
    }

    return arr;
  }

  public static boolean isInBounds(char[][] arr, int x, int y) {

    return x >= 0 && x < arr.length && y >= 0 && y < arr[x].length;
  }
}
