# Min Cost to Connect All Points

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an array `points` representing integer coordinates of some points on a 2D-plane, where `points[i] = [xi, yi]`.

The cost of connecting two points `[xi, yi]` and `[xj, yj]` is the  **manhattan distance**  between them: `|xi - xj| + |yi - yj|`, where `|val|` denotes the absolute value of `val`.

Return  *the minimum cost to make all points connected.*  All points are connected if there is  **exactly one**  simple path between any two points.

 

Original
Java
 **Example 1:** 

```
Input: points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
Output: 20
Explanation: 

We can connect the points as shown above to get the minimum cost of 20.
Notice that there is a unique path between every pair of points.

```

 **Example 2:** 

```
Input: points = [[3,12],[-2,5],[-4,1]]
Output: 18

```

 

 **Constraints:** 

- 1 <= points.length <= 1000
- -106 <= xi, yi <= 106
- All pairs (xi, yi) are distinct.

## Solution

**Language:** Java  
**Runtime:** 75 ms (beats 63.91%)  
**Memory:** 76.6 MB (beats 48.47%)  
**Submitted:** 2026-12-04T17:42:47.029Z  

```java
import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] visited = new boolean[n];
        // Min-Heap: {cost, point_index}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0});
        
        int minCost = 0;
        int edgesAdded = 0;
        
        while (edgesAdded < n) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int i = curr[1];
            
            if (visited[i]) continue;
            
            visited[i] = true;
            minCost += cost;
            edgesAdded++;
            
            // Baaki saare unvisited points ki distance calculate karo
            for (int j = 0; j < n; j++) {
                if (!visited[j]) {
                    int dist = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                    pq.add(new int[]{dist, j});
                }
            }
        }
        
        return minCost;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/min-cost-to-connect-all-points/)