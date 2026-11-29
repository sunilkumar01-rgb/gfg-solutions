# Reorder Routes to Make All Paths Lead to the City Zero

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

There are `n` cities numbered from `0` to `n - 1` and `n - 1` roads such that there is only one way to travel between two different cities (this network form a tree). Last year, The ministry of transport decided to orient the roads in one direction because they are too narrow.

Roads are represented by `connections` where `connections[i] = [ai, bi]` represents a road from city `ai` to city `bi`.

This year, there will be a big event in the capital (city `0`), and many people want to travel to this city.

Your task consists of reorienting some roads such that each city can visit the city `0`. Return the  **minimum**  number of edges changed.

It's  **guaranteed**  that each city can reach city `0` after reorder.

 

Original
Java
 **Example 1:** 

```
Input: n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
Output: 3
Explanation: Change the direction of edges show in red such that each node can reach the node 0 (capital).

```

 **Example 2:** 

```
Input: n = 5, connections = [[1,0],[1,2],[3,2],[3,4]]
Output: 2
Explanation: Change the direction of edges show in red such that each node can reach the node 0 (capital).

```

 **Example 3:** 

```
Input: n = 3, connections = [[1,0],[2,0]]
Output: 0

```

 

 **Constraints:** 

- 2 <= n <= 5 * 104
- connections.length == n - 1
- connections[i].length == 2
- 0 <= ai, bi <= n - 1
- ai != bi

## Solution

**Language:** Java  
**Runtime:** 32 ms (beats 93.46%)  
**Memory:** 118.1 MB (beats 38.94%)  
**Submitted:** 2026-11-29T17:22:28.977Z  

```java
import java.util.*;

class Solution {
    int count = 0;
    
    public int minReorder(int n, int[][] connections) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        for (int[] conn : connections) {
            adj.get(conn[0]).add(new int[]{conn[1], 1}); // Forward edge (needs reversal)
            adj.get(conn[1]).add(new int[]{conn[0], 0}); // Backward edge
        }
        
        boolean[] visited = new boolean[n];
        dfs(0, adj, visited);
        return count;
    }
    
    private void dfs(int node, ArrayList<ArrayList<int[]>> adj, boolean[] visited) {
        visited[node] = true;
        for (int[] neighbor : adj.get(node)) {
            if (!visited[neighbor[0]]) {
                if (neighbor[1] == 1) count++; // Agar edge city se bahar jaa raha hai
                dfs(neighbor[0], adj, visited);
            }
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/)