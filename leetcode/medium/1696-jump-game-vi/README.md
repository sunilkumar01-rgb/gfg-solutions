# Jump Game VI

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a  **0-indexed**  integer array `nums` and an integer `k`.

You are initially standing at index `0`. In one move, you can jump at most `k` steps forward without going outside the boundaries of the array. That is, you can jump from index `i` to any index in the range `[i + 1, min(n - 1, i + k)]`  **inclusive**.

You want to reach the last index of the array (index `n - 1`). Your  **score**  is the  **sum**  of all `nums[j]` for each index `j` you visited in the array.

Return  *the  **maximum score**  you can get*.

 

 **Example 1:** 

```
Input: nums = [1,-1,-2,4,-7,3], k = 2
Output: 7
Explanation: You can choose your jumps forming the subsequence [1,-1,4,3] (underlined above). The sum is 7.

```

 **Example 2:** 

```
Input: nums = [10,-5,-2,4,0,3], k = 3
Output: 17
Explanation: You can choose your jumps forming the subsequence [10,4,3] (underlined above). The sum is 17.

```

Original
Java
 **Example 3:** 

```
Input: nums = [1,-5,-20,4,-1,3,-6,-3], k = 2
Output: 0

```

 

 **Constraints:** 

- 1 <= nums.length, k <= 105
- -104 <= nums[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 24 ms (beats 65.69%)  
**Memory:** 81.1 MB (beats 80.64%)  
**Submitted:** 2026-12-08T17:43:57.174Z  

```java
import java.util.Deque;
import java.util.LinkedList;

class Solution {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        
        Deque<Integer> deque = new LinkedList<>();
        deque.offer(0); // Indexes store karega, values decreasing order me
        
        for (int i = 1; i < n; i++) {
            // Window se bahar wale index hatao
            while (deque.peekFirst() < i - k) {
                deque.pollFirst();
            }
            
            // Max score update karo
            dp[i] = nums[i] + dp[deque.peekFirst()];
            
            // Naye index ko deque me daalo (Monotonic maintain karo)
            while (!deque.isEmpty() && dp[deque.peekLast()] <= dp[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }
        return dp[n - 1];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/jump-game-vi/)