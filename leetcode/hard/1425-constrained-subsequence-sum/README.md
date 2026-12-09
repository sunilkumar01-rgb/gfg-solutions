# Constrained Subsequence Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an integer array `nums` and an integer `k`, return the maximum sum of a  **non-empty**  subsequence of that array such that for every two  **consecutive**  integers in the subsequence, `nums[i]` and `nums[j]`, where `i < j`, the condition `j - i <= k` is satisfied.

A  *subsequence*  of an array is obtained by deleting some number of elements (can be zero) from the array, leaving the remaining elements in their original order.

 

Original
Java
 **Example 1:** 

```
Input: nums = [10,2,-10,5,20], k = 2
Output: 37
Explanation: The subsequence is [10, 2, 5, 20].

```

 **Example 2:** 

```
Input: nums = [-1,-2,-3], k = 1
Output: -1
Explanation: The subsequence must be non-empty, so we choose the largest number.

```

 **Example 3:** 

```
Input: nums = [10,-2,-10,-5,20], k = 2
Output: 23
Explanation: The subsequence is [10, -2, -5, 20].

```

 

 **Constraints:** 

- 1 <= k <= nums.length <= 105
- -104 <= nums[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 42 ms (beats 26.94%)  
**Memory:** 116.1 MB (beats 29.68%)  
**Submitted:** 2026-12-09T14:06:12.164Z  

```java
import java.util.Deque;
import java.util.LinkedList;

class Solution {
    public int constrainedSubsetSum(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        Deque<Integer> deque = new LinkedList<>();
        int maxSum = nums[0];
        
        for (int i = 0; i < n; i++) {
            // Window se bahar wale index hatao
            while (!deque.isEmpty() && deque.peekFirst() < i - k) {
                deque.pollFirst();
            }
            
            // DP state update: Ya toh khud se shuru karo ya pichle best me add karo
            dp[i] = nums[i] + (deque.isEmpty() ? 0 : Math.max(0, dp[deque.peekFirst()]));
            maxSum = Math.max(maxSum, dp[i]);
            
            // Deque me current index daalo (Monotonic decreasing maintain karo)
            while (!deque.isEmpty() && dp[deque.peekLast()] <= dp[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }
        return maxSum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/constrained-subsequence-sum/)