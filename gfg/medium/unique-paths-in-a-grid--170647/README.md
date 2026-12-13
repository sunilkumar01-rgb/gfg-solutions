# Unique Paths in a Grid

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a 2d matrix  **grid[][]**  containing values 0 and 1 having the following meanings:

- 0 represents an open cell through which movement is allowed.
- 1 represents a blocked cell that cannot be traversed.

Starting from the top-left cell (0, 0), find the total number of distinct paths to reach the bottom-right cell. From any cell, movement is allowed only in the right and down directions, and a path is valid only if it passes through open cells.

 **Note:**  It is guaranteed that the answer fits within a 32-bit integer.

 **Examples:** 

```
Input: grid[][] = [[0, 0, 0], [0, 1, 0], [0, 0, 0]]
Output: 2
Explanation: There are two distinct paths from (0, 0) to (2, 2) while avoiding the blocked cell.
 
```

```
Input: grid[][] = [[1, 0, 1]]
Output: 0
Explanation: There is no possible path to reach the end.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T06:38:26.340Z  

```java
class Solution {
    public int uniquePaths(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        // Agar start ya end cell blocked hai, toh koi path nahi banega
        if (grid[0][0] == 1 || grid[n - 1][m - 1] == 1) {
            return 0;
        }

        int[][] dp = new int[n][m];
        dp[0][0] = 1;

        // Pehla column fill karo
        for (int i = 1; i < n; i++) {
            if (grid[i][0] == 0) {
                dp[i][0] = dp[i - 1][0];
            }
        }

        // Pehli row fill karo
        for (int j = 1; j < m; j++) {
            if (grid[0][j] == 0) {
                dp[0][j] = dp[0][j - 1];
            }
        }

        // Baaki grid fill karo
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (grid[i][j] == 0) {
                    // Number of paths to reach (i, j) = paths from top + paths from left
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }

        return dp[n - 1][m - 1];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/unique-paths-in-a-grid--170647/1)