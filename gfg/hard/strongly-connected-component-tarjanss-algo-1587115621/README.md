# Strongly Connected Components

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a directed graph with  **V**  vertices labeled from  **0**  to  **V - 1**, represented by an adjacency list **adj**, find all strongly connected components (SCCs) in the graph. A strongly connected component is a maximal set of vertices such that every vertex is reachable from every other vertex in the same set.

 **Note:**  Return all SCCs as a list of lists. Sort the vertices within each component in ascending order and sort the list of components in lexicographical order.

 **Examples:** 

```
Input: adj[][] = [[1], [2], [0, 3], [4], [3, 5], []]
Output: [[0, 1, 2], [3, 4], [5]]
Explanation:
  
As shown in the graph, there are three strongly connected components: [0, 1, 2], [3, 4], and [5]. After sorting the vertices within each component and arranging the list of components in lexicographical order, the final output becomes [[0, 1, 2], [3, 4], [5]].
```

```
Input: adj[][] = [[1], [2], [0]]
Output: [[0, 1, 2]]
Explanation:
   
All of the nodes are connected to each other. So, there's only one SCC as shown.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T06:29:30.239Z  

```java
import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Finish time ke hisaab se nodes ko stack me push karo
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Graph ko reverse karo
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i < V; i++) revAdj.add(new ArrayList<>());

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                revAdj.get(neighbor).add(i);
            }
        }

        // Step 3: Stack se nodes nikaal kar reversed graph par DFS chalao
        Arrays.fill(visited, false);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                ArrayList<Integer> scc = new ArrayList<>();
                dfs2(node, revAdj, visited, scc);
                Collections.sort(scc); // Current SCC ke vertices sort karo
                ans.add(scc);
            }
        }

        // Step 4: Saare SCCs ko lexicographical order me sort karo
        Collections.sort(ans, (a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        });

        return ans;
    }

    private void dfs1(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) dfs1(neighbor, adj, visited, stack);
        }
        stack.push(node);
    }

    private void dfs2(int node, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited, ArrayList<Integer> scc) {
        visited[node] = true;
        scc.add(node); // Node ko current SCC list me add karo
        for (int neighbor : revAdj.get(node)) {
            if (!visited[neighbor]) dfs2(neighbor, revAdj, visited, scc);
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/strongly-connected-component-tarjanss-algo-1587115621/1)