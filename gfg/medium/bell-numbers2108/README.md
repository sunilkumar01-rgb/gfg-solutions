# Bell Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer  **n**, representing a set of  **n**  distinct elements, find the number of ways to partition the set into one or more non-empty subsets.
 **Note:** The order of subsets does not matter, and every element must belong to exactly one subset.

 **Examples:** 

```
Input: n = 2
Output: 2
Explanation: Let the set be {1, 2}, the possible partitions are: {{1}, {2}} and {{1, 2}}. Hence, the answer is 2.
```

```
Input: n = 3
Output: 5
Explanation: Let the set be {1, 2, 3}, there are 5 distinct ways to partition the elements into one or more non-empty subsets. Hence, the answer is 5.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T14:10:33.862Z  

```java
class Solution {
    public int bellNumber(int n) {
        int MOD = 1000000007;

        // Bell Triangle (Aitken's array) banane ke liye DP
        int[][] dp = new int[n + 1][n + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            // Har row ka pehla element pichli row ke aakhri element ke barabar hota hai
            dp[i][0] = dp[i - 1][i - 1];

            for (int j = 1; j <= i; j++) {
                // Current element = left element + upar-left (diagonal) element
                dp[i][j] = (dp[i][j - 1] + dp[i - 1][j - 1]) % MOD;
            }
        }

        // Nth Bell number, Nth row ka pehla element hota hai
        return dp[n][0];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/bell-numbers2108/1)