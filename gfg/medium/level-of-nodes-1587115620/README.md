# Level of Node

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an undirected acyclic graph with  **V**  vertices numbered from  **0**  to  **V - 1**, represented by an adjacency list  **adj[][]**, and an integer  **x**, find the level of vertex x.

The level of a vertex is the minimum number of edges required to reach it from vertex  **0**.

Return -1 if vertex x is not reachable from vertex 0.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0, 3], [0, 4], [1], [2]], x = 4
 
Output: 2
Explanation: The path from vertex 0 to vertex 4 is 0 -> 2 -> 4, which contains 2 edges. Therefore, the level of vertex 4 is 2.

```

```
Input: adj[][] = [[1, 2], [0, 3], [0, 5], [1], [6], [2], [4]], x = 4
 
Output: -1
Explanation: Vertex 4 is not connected to vertex 0. Therefore, vertex 4 cannot be reached from vertex 0, so the answer is -1.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T17:54:07.101Z  

```java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();

        // Edge case: starting vertex 0 is always at level 0
        if (x == 0) {
            return 0;
        }

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        // Start BFS from vertex 0
        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process all nodes at the current level
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == x) {
                    return level;
                }

                // Visit all unvisited adjacent nodes
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }

            // Move to the next level
            level++;
        }

        // Vertex x is not reachable from vertex 0
        return -1;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/level-of-nodes-1587115620/1)