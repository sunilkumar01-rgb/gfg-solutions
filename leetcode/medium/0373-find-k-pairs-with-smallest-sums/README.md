# Find K Pairs with Smallest Sums

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two integer arrays `nums1` and `nums2` sorted in  **non-decreasing order**  and an integer `k`.

Define a pair `(u, v)` which consists of one element from the first array and one element from the second array.

Return  *the*  `k`  *pairs*  `(u1, v1), (u2, v2),..., (uk, vk)`  *with the smallest sums*.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,7,11], nums2 = [2,4,6], k = 3
Output: [[1,2],[1,4],[1,6]]
Explanation: The first 3 pairs are returned from the sequence: [1,2],[1,4],[1,6],[7,2],[7,4],[11,2],[7,6],[11,4],[11,6]

```

 **Example 2:** 

```
Input: nums1 = [1,1,2], nums2 = [1,2,3], k = 2
Output: [[1,1],[1,1]]
Explanation: The first 2 pairs are returned from the sequence: [1,1],[1,1],[1,2],[2,1],[1,2],[2,2],[1,3],[1,3],[2,3]

```

 

 **Constraints:** 

- 1 <= nums1.length, nums2.length <= 105
- -109 <= nums1[i], nums2[i] <= 109
- nums1 and nums2 both are sorted in non-decreasing order.
- 1 <= k <= 104
- k <= nums1.length * nums2.length

## Solution

**Language:** Java  
**Runtime:** 32 ms (beats 88.06%)  
**Memory:** 136.7 MB (beats 64.78%)  
**Submitted:** 2026-12-04T17:55:57.233Z  

```java
import java.util.*;

class Solution {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> ans = new ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k == 0) return ans;
        
        // Min-Heap stores: {sum, index1, index2}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        
        // Sirf pehle array ke min(k, length) elements push karo
        for (int i = 0; i < Math.min(k, nums1.length); i++) {
            pq.add(new int[]{nums1[i] + nums2[0], i, 0});
        }
        
        while (k-- > 0 && !pq.isEmpty()) {
            int[] curr = pq.poll();
            ans.add(Arrays.asList(nums1[curr[1]], nums2[curr[2]]));
            
            // Agar us row me aage elements hain, toh push karo
            if (curr[2] + 1 < nums2.length) {
                pq.add(new int[]{nums1[curr[1]] + nums2[curr[2] + 1], curr[1], curr[2] + 1});
            }
        }
        
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)