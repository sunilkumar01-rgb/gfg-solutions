# Bridges in Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an undirected graph represented by an adjacency list  **adj[][]**, where adj[i] contains all the nodes adjacent to vertex i, find all the bridges present in the graph.

- An edge in an undirected connected graph is called a Bridge if removing it increases the number of connected components (i.e., disconnects the graph).
- For a disconnected undirected graph, a bridge is still an edge whose removal increases the number of disconnected components.

 **Note:**  The bridges can be returned in any order, as the driver code will sort them before printing.

 **Examples:** 

```
Input: adj[][] = [[1, 2], [0], [0]]

Output: [[0, 1], [0, 2]]
Explanation: On removing edge (0, 1), you will not be able to reach node 0 and 2 from node 1. Also, on removing edge (0, 2), you will not be able to reach node 0 and 1 from node 2.
```

```
Input: adj[][] = [[1, 2], [0, 2], [0, 1, 3], [2]] 

Output: [[2, 3]]
Explanation: The edge between nodes 2 and 3 is the only Critical connection in the given graph.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T17:23:50.944Z  

```java
import java.util.*;

class Solution {
    int timer = 1;

    public ArrayList<ArrayList<Integer>> findBridges(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int[] tin = new int[n];
        int[] low = new int[n];
        ArrayList<ArrayList<Integer>> bridges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, -1, adj, visited, tin, low, bridges);
            }
        }
        return bridges;
    }

    private void dfs(int node, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int[] tin, int[] low, ArrayList<ArrayList<Integer>> bridges) {
        visited[node] = true;
        tin[node] = low[node] = timer++;

        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue;

            if (!visited[neighbor]) {
                dfs(neighbor, node, adj, visited, tin, low, bridges);
                low[node] = Math.min(low[node], low[neighbor]);

                // Agar bridge hai
                if (low[neighbor] > tin[node]) {
                    ArrayList<Integer> bridge = new ArrayList<>();
                    bridge.add(node);
                    bridge.add(neighbor);
                    bridges.add(bridge);
                }
            } else {
                low[node] = Math.min(low[node], tin[neighbor]);
            }
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/critical-connections/1)