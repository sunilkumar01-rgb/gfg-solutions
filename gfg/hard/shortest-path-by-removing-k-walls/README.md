# Shortest Path by Removing K walls

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a binary matrix  **mat[][]**, where 0 represents an empty cell and 1 represents a wall, and an integer k representing the maximum number of walls that can be removed.

- Starting from the top-left cell (0, 0), find the minimum number of steps required to reach the bottom-right cell (n - 1, m - 1).
- Movement is allowed in four directions: up, down, left, and right.
- During the traversal, at most k walls can be removed.
- If the destination cannot be reached, return -1.

 **Examples:** 

```
Input: k = 1, mat[][] = [[0, 0, 0], [0, 0, 1], [0, 1, 0]]
Output: 4
Explanation: Since k = 1, one wall may be removed. Removing the wall at cell (2, 1) or (1, 2) opens a path connecting the start and destination cells. Following this path reaches the bottom-right corner in 4 steps.

```

```
Input: k = 0, mat[][] = [[0, 1], [1, 0]]
Output: -1
Explanation: Since k = 0, no walls can be removed. Every possible path from the start cell to the destination is blocked by a wall, so the destination cannot be reached.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T08:33:53.643Z  

```java
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int shortestPath(int k, int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        // Agar start hi destination hai
        if (n == 1 && m == 1) return 0;

        // Queue store karegi: {row, col, remaining_k, distance}
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0, k, 0});

        // Visited array: 3D array jisme track hoga ki kis cell par kitne k bache hue ke saath pahunche
        boolean[][][] visited = new boolean[n][m][k + 1];
        visited[0][0][k] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1], remK = curr[2], dist = curr[3];

            // 4 directions me move karo
            for (int i = 0; i < 4; i++) {
                int nr = r + dx[i];
                int nc = c + dy[i];

                // Boundary check
                if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                    // Agar wall hai aur k bacha nahi hai
                    if (mat[nr][nc] == 1 && remK == 0) continue;

                    // Naya k calculate karo
                    int nextK = remK - (mat[nr][nc] == 1 ? 1 : 0);

                    // Agar is state par pehle nahi aaye hain
                    if (!visited[nr][nc][nextK]) {
                        // Destination par pahunch gaye
                        if (nr == n - 1 && nc == m - 1) {
                            return dist + 1;
                        }

                        visited[nr][nc][nextK] = true;
                        q.add(new int[]{nr, nc, nextK, dist + 1});
                    }
                }
            }
        }

        return -1;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/shortest-path-by-removing-k-walls/1)