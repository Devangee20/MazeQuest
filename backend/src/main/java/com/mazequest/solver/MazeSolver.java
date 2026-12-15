package com.mazequest.solver;

import com.mazequest.model.Maze;
import java.util.ArrayList;
import java.util.List;

public class MazeSolver {
  private Maze maze;
    private boolean[][] visited;
    private List<int[]> path;

    public MazeSolver(Maze maze) {
        this.maze = maze;
    } 

    public List<int[]> solveMaze() {//method to initialize the parameters for everything 

    int r = maze.rows();
    int c = maze.column();

    visited = new boolean[r][c];
    path = new ArrayList<>();

    if(!solve(0,0))return new ArrayList<>();
    
    return path;
    }

     private boolean solve(int i,int j){//actual logoc builder
     
     if(!maze.isValidCell(i,j)){
      return false;
     }

     if(!maze.isOpen(i, j)){
      return false;
     }

     if(visited[i][j]){
      return false;
     }
     visited[i][j] = true;

     path.add(new int[]{i,j});

     if(i == maze.rows()-1 && j == maze.column()-1){
      return true;
     }

     if(solve(i+1,j))return true;
     if(solve(i-1,j))return true;
     if(solve(i,j+1))return true;
     if(solve(i,j-1))return true;
     
      
     path.remove(path.size()-1);
    
     return false;
 }
}

   
    



 