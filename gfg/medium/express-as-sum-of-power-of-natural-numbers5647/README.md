# Express as Sum of Xth Powers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers  **n** and  **x**, find the number of ways to express n as the sum of the xth power of unique natural numbers.

Each natural number can be used at most once. Return the total number of ways modulo 109 + 7.

 **Examples:** 

```
Input: n = 10, x = 2
Output: 1 
Explanation: 10 = 12 + 32, Hence total 1 possibility. 

```

```
Input: n = 100, x = 2
Output: 3
Explanation: 100 = 102, 62 + 82 and 12 + 32 + 42 + 52 + 72 Hence total 3 possibilities. 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T17:38:36.250Z  

```java
class Solution {
    static final int MOD = 1000000007;

    public int numOfWays(int n, int x) {
        // dp[i] matlab sum 'i' banane ke total tarike
        long[] dp = new long[n + 1];
        dp[0] = 1; // 0 banane ka 1 tarika (kuch na lena)

        // Har unique natural number ko ek-ek karke check karo
        for (int i = 1; ; i++) {
            long power = 1;
            // i^x calculate karo
            for (int j = 0; j < x; j++) {
                power *= i;
                if (power > n) break;
            }

            // Agar power n se bada ho gaya, toh aage ke numbers ki power aur bhi badi hogi
            if (power > n) break;

            // 0-1 Knapsack logic (Peeche se aage dp update karo taaki ek number ek hi baar use ho)
            for (int sum = n; sum >= power; sum--) {
                dp[sum] = (dp[sum] + dp[(int)(sum - power)]) % MOD;
            }
        }

        return (int) dp[n];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/express-as-sum-of-power-of-natural-numbers5647/1)