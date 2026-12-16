# Longest Non-Decreasing Subarray After Replacing at Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You are allowed to replace  **at most**  one element in the array with any other integer value of your choice.

Return the length of the  **longest non-decreasing subarray**  that can be obtained after performing at most one replacement.

An array is said to be  **non-decreasing**  if each element is greater than or equal to its previous one (if it exists).

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [1,2,3,1,2]

 **Output:**  4

 **Explanation:** 

Replacing `nums[3] = 1` with 3 gives the array [1, 2, 3, 3, 2].

The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.

 **Example 2:** 

 **Input:**  nums = [2,2,2,2,2]

 **Output:**  5

 **Explanation:** 

All elements in `nums` are equal, so it is already non-decreasing and the entire `nums` forms a subarray of length 5.

 

 **Constraints:** 

- 1 <= nums.length <= 105
- -109 <= nums[i] <= 109​​​​​​​

## Solution

**Language:** Java  
**Runtime:** 16 ms (beats 71.95%)  
**Memory:** 116.8 MB (beats 64.63%)  
**Submitted:** 2026-12-16T17:50:10.833Z  

```java
import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, 1);
        Arrays.fill(suff, 1);
        int best = 1;

        for (int k = 1; k < n; k++) {
            if (nums[k - 1] <= nums[k]) {
                pref[k] = pref[k - 1] + 1;
            }
            best = Math.max(best, Math.min(n, pref[k] + 1));
        }

        for (int k = n - 2; k >= 0; k--) {
            if (nums[k] <= nums[k + 1]) {
                suff[k] = suff[k + 1] + 1;
            }
        }

        for (int k = 1; k < n - 1; k++) {
            if (nums[k - 1] <= nums[k + 1]) {
                best = Math.max(best, pref[k - 1] + 1 + suff[k + 1]);
            }
        }

        return best;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)