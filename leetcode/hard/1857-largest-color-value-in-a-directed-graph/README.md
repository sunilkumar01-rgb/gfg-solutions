# Largest Color Value in a Directed Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

There is a  **directed graph**  of `n` colored nodes and `m` edges. The nodes are numbered from `0` to `n - 1`.

You are given a string `colors` where `colors[i]` is a lowercase English letter representing the  **color**  of the `ith` node in this graph (**0-indexed**). You are also given a 2D array `edges` where `edges[j] = [aj, bj]` indicates that there is a  **directed edge**  from node `aj` to node `bj`.

A valid  **path**  in the graph is a sequence of nodes `x1 -> x2 -> x3 ->... -> xk` such that there is a directed edge from `xi` to `xi+1` for every `1 <= i < k`. The  **color value**  of the path is the number of nodes that are colored the  **most frequently**  occurring color along that path.

Return  *the  **largest color value**  of any valid path in the given graph, or* `-1` *if the graph contains a cycle*.

 

Original
Java
 **Example 1:** 

```
Input: colors = "abaca", edges = [[0,1],[0,2],[2,3],[3,4]]
Output: 3
Explanation: The path 0 -> 2 -> 3 -> 4 contains 3 nodes that are colored "a" (red in the above image).

```

 **Example 2:** 

```
Input: colors = "a", edges = [[0,0]]
Output: -1
Explanation: There is a cycle from 0 to 0.

```

 

 **Constraints:** 

- n == colors.length
- m == edges.length
- 1 <= n <= 105
- 0 <= m <= 105
- colors consists of lowercase English letters.
- 0 <= aj, bj < n

## Solution

**Language:** Java  
**Runtime:** 76 ms (beats 48.79%)  
**Memory:** 164.3 MB (beats 35.99%)  
**Submitted:** 2026-12-11T04:18:36.180Z  

```java
import java.util.*;

class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        int[] indegree = new int[n];
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        
        // dp[node][color] = max count of color in path ending at node
        int[][] dp = new int[n][26];
        Queue<Integer> q = new LinkedList<>();
        
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.add(i);
            dp[i][colors.charAt(i) - 'a'] = 1;
        }
        
        int visited = 0;
        int ans = 0;
        
        while (!q.isEmpty()) {
            int u = q.poll();
            visited++;
            ans = Math.max(ans, dp[u][colors.charAt(u) - 'a']);
            
            for (int v : adj.get(u)) {
                for (int c = 0; c < 26; c++) {
                    int add = (colors.charAt(v) - 'a' == c) ? 1 : 0;
                    dp[v][c] = Math.max(dp[v][c], dp[u][c] + add);
                }
                indegree[v]--;
                if (indegree[v] == 0) q.add(v);
            }
        }
        
        return visited == n ? ans : -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/largest-color-value-in-a-directed-graph/)