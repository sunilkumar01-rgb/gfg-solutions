# Count Paths from Top Left to Bottom Right

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers  **m**  and  **n**  representing the number of rows and columns of a grid, respectively, find the number of distinct paths from the top-left cell (0, 0) to the bottom-right cell (m - 1, n - 1). From any cell, you can move only right or down.

 **Note:**  The answer is guaranteed to fit within a 32-bit integer.

 **Examples:** 

```
Input: m = 2, n = 3
Output: 3
Explanation: There are three distinct paths from the top-left cell to the bottom-right cell.
 
```

```
Input: m = 1, n = 4
Output: 1
Explanation: There is only one possible path from the top-left cell to the bottom-right cell.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T04:20:39.125Z  

```java
class Solution {
    long numberOfPaths(int m, int n) {
        long MOD = 1000000007;
        // Total steps = (m-1) + (n-1)
        // Hum (m-1) down steps choose kar rahe hain total steps me se
        int N = m + n - 2;
        int R = Math.min(m - 1, n - 1);

        long res = 1;
        // nCr calculation
        for (int i = 1; i <= R; i++) {
            res = (res * (N - R + i)) % MOD;
            res = (res * modInverse(i, MOD)) % MOD;
        }
        return res;
    }

    private long modInverse(long a, long m) {
        return power(a, m - 2, m);
    }

    private long power(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/number-of-paths0926/1)