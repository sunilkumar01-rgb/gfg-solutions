# Count Distinct Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string  **str**  consisting of lowercase english alphabets, find the number of distinct subsequences of the string

 **Note:**  Answer can be very large, so, return answer modulo 109+7.

 **Examples:** 

```
Input: str = "gfg"
Output: 7
Explanation: 
The seven distinct subsequences are "", "g", "f", "gf", "fg", "gg" and "gfg".
```

```
Input: str = "ggg"
Output: 4
Explanation: 
The four distinct subsequences are "", "g", "gg", "ggg".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T16:33:57.205Z  

```java
import java.util.Arrays;

class Solution {
    int distinctSubseq(String str) {
        int n = str.length();
        long MOD = 1000000007;
        long[] dp = new long[n + 1];
        dp[0] = 1; // Empty subsequence count hota hai

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 1; i <= n; i++) {
            dp[i] = (2 * dp[i - 1]) % MOD;

            int ch = str.charAt(i - 1) - 'a';

            // Agar character pehle aa chuka hai, toh uske duplicate subsequences hatao
            if (last[ch] != -1) {
                dp[i] = (dp[i] - dp[last[ch]]) % MOD;
                if (dp[i] < 0) dp[i] += MOD;
            }

            last[ch] = i - 1;
        }

        // Is question me empty subsequence bhi count hota hai, isliye -1 nahi karenge
        return (int) dp[n];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/number-of-distinct-subsequences0909/1)