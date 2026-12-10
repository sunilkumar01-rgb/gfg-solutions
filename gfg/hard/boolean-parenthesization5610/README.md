# Boolean Parenthesization

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string  **s**  representing a valid boolean expression, count the number of ways to parenthesize it so that it evaluates to true. The symbols are 'T' for true and 'F' for false, and the operators are '&' for AND, '|' for OR and '^' for XOR. Since the answer can be large, return it modulo 109+7.

 **Examples:** 

```
Input: s = "T|T&F^T"
Output: 4
Explanation: The expression evaluates to true in 4 ways: ((T|T)&(F^T)), (T|(T&(F^T))), (((T|T)&F)^T) and (T|((T&F)^T)).
```

```
Input: s = "F&T"
Output: 0
Explanation: The only parenthesization is F&T, which evaluates to false.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T10:22:38.086Z  

```java
class Solution {
    static int countWays(String s) {
        int n = s.length();
        int MOD = 1000000007; // 10^9 + 7

        // dpTrue[i][j] = substring s[i...j] ke evaluate hone ke kitne tarike hain jisse True aaye
        long[][] dpTrue = new long[n][n];
        long[][] dpFalse = new long[n][n];

        // Base case: Single characters (length 1)
        for (int i = 0; i < n; i += 2) {
            if (s.charAt(i) == 'T') dpTrue[i][i] = 1;
            else dpFalse[i][i] = 1;
        }

        // Length of expression (2, 4, 6...)
        for (int len = 2; len < n; len += 2) {
            for (int i = 0; i < n - len; i += 2) {
                int j = i + len;

                for (int k = i + 1; k < j; k += 2) {
                    char op = s.charAt(k);
                    long lt = dpTrue[i][k - 1], lf = dpFalse[i][k - 1];
                    long rt = dpTrue[k + 1][j], rf = dpFalse[k + 1][j];

                    if (op == '&') {
                        dpTrue[i][j] = (dpTrue[i][j] + lt * rt) % MOD;
                        dpFalse[i][j] = (dpFalse[i][j] + lt * rf + lf * rt + lf * rf) % MOD;
                    } else if (op == '|') {
                        dpTrue[i][j] = (dpTrue[i][j] + lt * rt + lt * rf + lf * rt) % MOD;
                        dpFalse[i][j] = (dpFalse[i][j] + lf * rf) % MOD;
                    } else if (op == '^') {
                        dpTrue[i][j] = (dpTrue[i][j] + lt * rf + lf * rt) % MOD;
                        dpFalse[i][j] = (dpFalse[i][j] + lt * rt + lf * rf) % MOD;
                    }
                }
            }
        }

        return (int) dpTrue[0][n - 1];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/boolean-parenthesization5610/1)