# Matchsticks to Square

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `matchsticks` where `matchsticks[i]` is the length of the `ith` matchstick. You want to use  **all the matchsticks**  to make one square. You  **should not break**  any stick, but you can link them up, and each matchstick must be used  **exactly one time**.

Return `true` if you can make this square and `false` otherwise.

 

Original
Java
 **Example 1:** 

```
Input: matchsticks = [1,1,2,2,2]
Output: true
Explanation: You can form a square with length 2, one side of the square came two sticks with length 1.

```

 **Example 2:** 

```
Input: matchsticks = [3,3,3,3,4]
Output: false
Explanation: You cannot find a way to form a square with all the matchsticks.

```

 

 **Constraints:** 

- 1 <= matchsticks.length <= 15
- 1 <= matchsticks[i] <= 108

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 78.77%)  
**Memory:** 42.7 MB (beats 65.43%)  
**Submitted:** 2026-11-28T17:05:29.850Z  

```java
import java.util.Arrays;

class Solution {
    public boolean makesquare(int[] matchsticks) {
        int total = 0;
        for (int m : matchsticks) total += m;
        if (total % 4 != 0) return false;
        
        int target = total / 4;
        Arrays.sort(matchsticks);
        reverse(matchsticks);
        
        int[] sides = new int[4];
        return backtrack(matchsticks, sides, 0, target);
    }
    
    private boolean backtrack(int[] nums, int[] sides, int index, int target) {
        if (index == nums.length) return true;
        
        for (int i = 0; i < 4; i++) {
            if (sides[i] + nums[index] <= target) {
                sides[i] += nums[index];
                if (backtrack(nums, sides, index + 1, target)) return true;
                sides[i] -= nums[index];
            }
            if (sides[i] == 0) break; // Optimization
        }
        return false;
    }
    
    private void reverse(int[] arr) {
        int i = 0, j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++; j--;
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/matchsticks-to-square/)