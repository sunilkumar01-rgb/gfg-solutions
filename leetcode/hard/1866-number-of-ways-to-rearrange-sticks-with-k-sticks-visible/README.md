# Number of Ways to Rearrange Sticks With K Sticks Visible

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

There are `n` uniquely-sized sticks whose lengths are integers from `1` to `n`. You want to arrange the sticks such that  **exactly**  `k` sticks are  **visible**  from the left. A stick is  **visible**  from the left if there are no  **longer**  sticks to the  **left**  of it.

- For example, if the sticks are arranged [1,3,2,5,4], then the sticks with lengths 1, 3, and 5 are visible from the left.

Given `n` and `k`, return  *the  **number**  of such arrangements*. Since the answer may be large, return it  **modulo**  `109 + 7`.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 2
Output: 3
Explanation: [1,3,2], [2,3,1], and [2,1,3] are the only arrangements such that exactly 2 sticks are visible.
The visible sticks are underlined.

```

 **Example 2:** 

```
Input: n = 5, k = 5
Output: 1
Explanation: [1,2,3,4,5] is the only arrangement such that all 5 sticks are visible.
The visible sticks are underlined.

```

 **Example 3:** 

```
Input: n = 20, k = 11
Output: 647427950
Explanation: There are 647427950 (mod 109 + 7) ways to rearrange the sticks such that exactly 11 sticks are visible.

```

 

 **Constraints:** 

- 1 <= n <= 1000
- 1 <= k <= n

## Solution

**Language:** Java  
**Runtime:** 29 ms (beats 71.80%)  
**Memory:** 78.4 MB (beats 21.03%)  
**Submitted:** 2026-12-02T17:29:53.637Z  

```java
class Solution {
    public int rearrangeSticks(int n, int k) {
        long MOD = 1000000007;
        // dp[i][j] = i sticks me se j visible sticks banane ke tarike
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                // 1. Sabse badi stick ko pehle rakho (j-1 visible bache) -> dp[i-1][j-1]
                // 2. Sabse badi stick ko baaki (i-1) positions me se kisi me rakho -> (i-1) * dp[i-1][j]
                dp[i][j] = (dp[i - 1][j - 1] + (i - 1) * dp[i - 1][j]) % MOD;
            }
        }
        
        return (int) dp[n][k];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/)