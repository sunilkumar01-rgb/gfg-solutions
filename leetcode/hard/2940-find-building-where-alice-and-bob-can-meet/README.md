# Find Building Where Alice and Bob Can Meet

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a  **0-indexed**  array `heights` of positive integers, where `heights[i]` represents the height of the `ith` building.

If a person is in building `i`, they can move to any other building `j` if and only if `i < j` and `heights[i] < heights[j]`.

You are also given another array `queries` where `queries[i] = [ai, bi]`. On the `ith` query, Alice is in building `ai` while Bob is in building `bi`.

Return  *an array*  `ans`  *where*  `ans[i]`  *is  **the index of the leftmost building**  where Alice and Bob can meet on the*  `ith`  *query*.  *If Alice and Bob cannot move to a common building on query*  `i`,  *set*  `ans[i]`  *to*  `-1`.

 

Original
Java
 **Example 1:** 

```
Input: heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]
Output: [2,5,-1,5,2]
Explanation: In the first query, Alice and Bob can move to building 2 since heights[0] < heights[2] and heights[1] < heights[2]. 
In the second query, Alice and Bob can move to building 5 since heights[0] < heights[5] and heights[3] < heights[5]. 
In the third query, Alice cannot meet Bob since Alice cannot move to any other building.
In the fourth query, Alice and Bob can move to building 5 since heights[3] < heights[5] and heights[4] < heights[5].
In the fifth query, Alice and Bob are already in the same building.  
For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.

```

 **Example 2:** 

```
Input: heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]
Output: [7,6,-1,4,6]
Explanation: In the first query, Alice can directly move to Bob's building since heights[0] < heights[7].
In the second query, Alice and Bob can move to building 6 since heights[3] < heights[6] and heights[5] < heights[6].
In the third query, Alice cannot meet Bob since Bob cannot move to any other building.
In the fourth query, Alice and Bob can move to building 4 since heights[3] < heights[4] and heights[0] < heights[4].
In the fifth query, Alice can directly move to Bob's building since heights[1] < heights[6].
For ans[i] != -1, It can be shown that ans[i] is the leftmost building where Alice and Bob can meet.
For ans[i] == -1, It can be shown that there is no building where Alice and Bob can meet.

```

 

 **Constraints:** 

- 1 <= heights.length <= 5 * 104
- 1 <= heights[i] <= 109
- 1 <= queries.length <= 5 * 104
- queries[i] = [ai, bi]
- 0 <= ai, bi <= heights.length - 1

## Solution

**Language:** Java  
**Runtime:** 99 ms (beats 40.17%)  
**Memory:** 200 MB (beats 7.26%)  
**Submitted:** 2026-12-10T09:44:00.000Z  

```java
import java.util.*;

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int q = queries.length;
        int[] ans = new int[q];
        Arrays.fill(ans, -1);
        
        // Group queries by their rightmost index
        List<List<int[]>> groupedQueries = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            groupedQueries.add(new ArrayList<>());
        }
        
        for (int i = 0; i < q; i++) {
            int a = queries[i][0];
            int b = queries[i][1];
            
            if (a > b) {
                int temp = a;
                a = b;
                b = temp;
            }
            
            // Direct case: Same building or Alice can jump directly to Bob
            if (a == b || heights[a] < heights[b]) {
                ans[i] = b;
            } else {
                // Complex case: Need to find a building > b with height > max(heights[a], heights[b])
                groupedQueries.get(b).add(new int[]{Math.max(heights[a], heights[b]), i});
            }
        }
        
        // Monotonic Stack: Store indices of buildings with decreasing heights
        Stack<Integer> stack = new Stack<>();
        
        // Process from right to left
        for (int i = n - 1; i >= 0; i--) {
            // Maintain decreasing order in stack
            while (!stack.isEmpty() && heights[stack.peek()] <= heights[i]) {
                stack.pop();
            }
            
            // Answer all queries that end at index 'i'
            for (int[] query : groupedQueries.get(i)) {
                int reqHeight = query[0];
                int queryIdx = query[1];
                
                // We need the leftmost building to the right of 'i' with height > reqHeight
                // Since stack is monotonically decreasing (in terms of height), we can binary search
                
                // Find the rightmost element in the stack that satisfies the condition (which will be leftmost in index)
                int left = 0, right = stack.size() - 1;
                int bestIndex = -1;
                
                while (left <= right) {
                    int mid = left + (right - left) / 2;
                    // Since stack is top-down decreasing, bottom has largest indices, top has smallest indices
                    int stackIdx = stack.size() - 1 - mid; 
                    int buildingIdx = stack.get(stackIdx);
                    
                    if (heights[buildingIdx] > reqHeight) {
                        bestIndex = buildingIdx;
                        right = mid - 1; // Try to find a smaller index
                    } else {
                        left = mid + 1;
                    }
                }
                
                ans[queryIdx] = bestIndex;
            }
            
            // Push current building to stack
            stack.push(i);
        }
        
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/)