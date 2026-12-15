package com.mazequest;


import com.mazequest.model.Maze;
import com.mazequest.solver.MazeSolver;
import java.util.List;
import java.util.Arrays;

public class MazeRunner {
 public static void main(String[] args) {

        int[][] grid = {
            {0, 1, 0, 0},
            {0, 0, 0, 1},
            {1, 0, 0, 0},
            {1, 1, 0, 0}
        };

        Maze maze = new Maze(grid);
        MazeSolver solver = new MazeSolver(maze);

        List<int[]> path = solver.solveMaze();

        for (int[] cell : path) {
            System.out.println(Arrays.toString(cell));
        }
    }  
}
