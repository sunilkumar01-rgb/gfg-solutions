# Maximum Score from Performing Multiplication Operations

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given two  **0-indexed**  integer arrays `nums` and `multipliers` of size `n` and `m` respectively, where `n >= m`.

You begin with a score of `0`. You want to perform  **exactly**  `m` operations. On the `ith` operation (**0-indexed**) you will:

- Choose one integer x from either the start or the end of the array nums.
- Add multipliers[i] * x to your score. Note that multipliers[0] corresponds to the first operation, multipliers[1] to the second operation, and so on.
- Remove x from nums.

Return  *the  **maximum**  score after performing* `m`  *operations.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3], multipliers = [3,2,1]
Output: 14
Explanation: An optimal solution is as follows:
- Choose from the end, [1,2,3], adding 3 * 3 = 9 to the score.
- Choose from the end, [1,2], adding 2 * 2 = 4 to the score.
- Choose from the end, [1], adding 1 * 1 = 1 to the score.
The total score is 9 + 4 + 1 = 14.
```

 **Example 2:** 

```
Input: nums = [-5,-3,-3,-2,7,1], multipliers = [-10,-5,3,4,6]
Output: 102
Explanation: An optimal solution is as follows:
- Choose from the start, [-5,-3,-3,-2,7,1], adding -5 * -10 = 50 to the score.
- Choose from the start, [-3,-3,-2,7,1], adding -3 * -5 = 15 to the score.
- Choose from the start, [-3,-2,7,1], adding -3 * 3 = -9 to the score.
- Choose from the end, [-2,7,1], adding 1 * 4 = 4 to the score.
- Choose from the end, [-2,7], adding 7 * 6 = 42 to the score. 
The total score is 50 + 15 - 9 + 4 + 42 = 102.

```

 

 **Constraints:** 

- n == nums.length
- m == multipliers.length
- 1 <= m <= 300
- m <= n <= 105
- -1000 <= nums[i], multipliers[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 84.17%)  
**Memory:** 63.1 MB (beats 96.40%)  
**Submitted:** 2026-12-10T09:30:15.101Z  

```java
class Solution {
    public int maximumScore(int[] nums, int[] multipliers) {
        int n = nums.length;
        int m = multipliers.length;
        
        // dp[i][j] matlab: humne left se 'i' numbers liye hain aur total 'j' operations ho chuke hain
        // Isliye right se (j - i) numbers liye honge.
        int[][] dp = new int[m + 1][m + 1];
        
        // Peeche se aage (bottom-up DP) calculate karo
        for (int i = m - 1; i >= 0; i--) {
            for (int left = i; left >= 0; left--) {
                int right = n - 1 - (i - left);
                
                // Left se number uthao
                int takeLeft = nums[left] * multipliers[i] + dp[i + 1][left + 1];
                
                // Right se number uthao
                int takeRight = nums[right] * multipliers[i] + dp[i + 1][left];
                
                dp[i][left] = Math.max(takeLeft, takeRight);
            }
        }
        
        return dp[0][0];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-score-from-performing-multiplication-operations/)