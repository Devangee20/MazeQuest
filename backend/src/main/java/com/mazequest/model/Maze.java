package com.mazequest.model;

public class Maze {
private int[][] grid;

public Maze(int[][] grid){
    this.grid = grid;
} 

public int rows(){
    int r = grid.length;
    return r;

}

public int column(){
    int c = grid[0].length;
    return c;
}

public  boolean isValidCell(int r,int c){
 return r >= 0 && r < grid.length &&
               c >= 0 && c < grid[r].length;
}

public boolean isOpen(int r,int c){
  return isValidCell(r, c) && grid[r][c] == 0;
}
}
