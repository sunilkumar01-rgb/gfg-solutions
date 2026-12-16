# euler-circuit-and-path

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T17:52:43.710Z  

```java
import java.util.*;

class Solution {
    public int isEulerCircuit(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        int startNode = -1;

        // Start node dhundho jiske paas edges hon
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0) {
                startNode = i;
                break;
            }
        }

        // Agar koi edge hi nahi hai, toh Euler Circuit hoga
        if (startNode == -1) return 2;

        // DFS chalao start node se
        dfs(startNode, adj, visited);

        // Check karo ki saare edges wale nodes connected hain ya nahi
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() > 0 && !visited[i]) {
                return 0; // Graph disconnected hai
            }
        }

        // Odd degree wale nodes count karo
        int oddDegreeCount = 0;
        for (int i = 0; i < V; i++) {
            if (adj.get(i).size() % 2 != 0) {
                oddDegreeCount++;
            }
        }

        // 0 odd degree = Euler Circuit (2)
        // 2 odd degree = Euler Path (1)
        // Baaki sab = No path (0)
        if (oddDegreeCount == 0) return 2;
        if (oddDegreeCount == 2) return 1;
        return 0;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/euler-circuit-and-path/1)