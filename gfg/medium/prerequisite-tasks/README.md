# Prerequisite Tasks

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given **n**  tasks numbered from 0 to n - 1 and a list of prerequisite pairs  **pre[][]**, where each pair [a, b] means that task b must be completed before task a, determine whether it is possible to complete all the tasks.

Return **true**  if all tasks can be finished; otherwise, return  **false**.

 **Examples:** 

```
Input: n = 4,  pre[][] = [[2, 0], [2, 1], [3, 2]]
Output: true
Explanation: 
To finish task 2, you must first finish 0 and 1.
To finish task 3, you must first finish 2.
All tasks can be completed in the order [0, 1, 2, 3] or [1, 0, 2, 3].
```

```
Input: n = 3, pre[][] = [[0, 1], [1, 2], [2, 0]]
Output: false
Explanation: 
To finish task 0, you must first finish 1. 
To finish task 1, you must first finish 2. 
To finish task 2, you must first finish 0.
Since each task depends on the other, it is impossible to complete all.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T17:24:11.597Z  

```java
import java.util.*;

class Solution {
    public boolean prerequisiteTasks(int n, int[][] pre) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[] indegree = new int[n];

        // Graph banao aur indegree calculate karo
        for (int[] p : pre) {
            adj.get(p[1]).add(p[0]);
            indegree[p[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.add(i);
        }

        int count = 0;
        while (!q.isEmpty()) {
            int node = q.poll();
            count++;
            for (int neighbor : adj.get(node)) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) q.add(neighbor);
            }
        }

        return count == n;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/prerequisite-tasks/1)