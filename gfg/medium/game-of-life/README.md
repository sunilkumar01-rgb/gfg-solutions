# Conway's Game Of Life

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Consider a binary matrix  **mat[][]**, where each cell represents either a  **dead** (0) or  **live** (1) state. This configuration represents a generation, and your task is to compute the next generation of the matrix based on the following rules:

- Any live cell with fewer than two live (< 2) neighbours dies as if caused by underpopulation.
- Any live cell with two or three live (= 2 or 3) neighbours lives on to the next generation.
- Any live cell with more than three live (> 3) neighbours dies, as if by overpopulation.
- Any dead cell with exactly three live (= 3) neighbours becomes a live cell, as if by reproduction.

Neighbours are the cells connected horizontally, vertically, or diagonally to a given cell (i.e., all 8 adjacent cells are considered neighbours).

 **Note:**  The neighbour cells that lie outside the matrix mat[][] are considered dead. The updation of all cells should be done based on the original values of the matrix, not on the values that are being updated during the process. You do not need to return anything, modify the matrix in-place.

 **Examples:** 

```
Input: mat[][] = [[0, 1, 0], [0, 0, 1], [1, 1, 1], [0, 0, 0]]
Output: [[0, 0, 0], [1, 0, 1], [0, 1, 1], [0, 1, 0]]
Explanation: Each cell's next state is determined by counting its eight adjacent neighbours in the original matrix.
- The live cell at (0, 1) has only one live neighbour, so it dies due to underpopulation.
- The dead cell at (1, 0) has exactly three live neighbours, so it becomes alive.
- The live cell at (1, 2) has three live neighbours, so it remains alive.
- The live cell at (2, 0) has one live neighbour, so it dies.
- The live cells at (2, 1) and (2, 2) survive because each has two or three live neighbours.
- The dead cell at (3, 1) has exactly three live neighbours, so it becomes alive.
Applying the rules to every cell produces the resulting matrix.
```

```
Input: mat[][] = [[1,1], [1,0]]
Output: [[1,1], [1,1]]
Explanation: 
- The live cell at (0, 0) has two live neighbours, so it remains alive.
- The live cell at (0, 1) has two live neighbours, so it remains alive.
- The live cell at (1, 0) has two live neighbours, so it remains alive.
- The dead cell at (1, 1) has exactly three live neighbours, so it becomes alive.
Therefore, all four cells are alive in the next generation.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T10:11:40.857Z  

```java
class Solution {
    public void findNextGen(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        // 8 directions (up, down, left, right, diagonals)
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int liveNeighbors = 0;

                // Count live neighbors
                for (int k = 0; k < 8; k++) {
                    int nr = i + dx[k];
                    int nc = j + dy[k];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        // 1 ya -1 dono ka matlab original state me alive tha
                        if (Math.abs(mat[nr][nc]) == 1) {
                            liveNeighbors++;
                        }
                    }
                }

                // Apply rules (In-place update using 2 and -1)
                if (mat[i][j] == 1) {
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        mat[i][j] = -1; // Alive -> Dead
                    }
                } else if (mat[i][j] == 0) {
                    if (liveNeighbors == 3) {
                        mat[i][j] = 2; // Dead -> Alive
                    }
                }
            }
        }

        // Final state update
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == -1) {
                    mat[i][j] = 0;
                } else if (mat[i][j] == 2) {
                    mat[i][j] = 1;
                }
            }
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/game-of-life/1)