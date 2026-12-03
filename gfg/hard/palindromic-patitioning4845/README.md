# Palindromic Partitioning

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string  **s**, a partitioning of the string is a palindrome partitioning if every sub-string of the partition is a palindrome. Find the fewest cuts needed for palindrome partitioning of the given string.

 **Examples:** 

```
Input: s = "geek" 
Output: 2 
Explanation: We need to make minimum 2 cuts, i.e., "g | ee | k".
```

```
Input: s = "aaaa" 
Output: 0
Explanation: The string is already a palindrome.
```

```
Input: s = "ababbbabbababa" 
Output: 3
Explanation: We need to make minimum 3 cuts, i.e., "aba | bb | babbab | aba".
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-03T16:20:42.953Z  

```java
class Solution {
    public int palPartition(String s) {
        int n = s.length();
        if (n == 0) return 0;

        // dp[i] = minimum cuts needed for substring s[0...i]
        int[] dp = new int[n];
        // isPal[i][j] = true agar s[i...j] palindrome hai
        boolean[][] isPal = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            dp[i] = i; // Worst case: har character ko alag karna pade (i cuts)

            for (int j = 0; j <= i; j++) {
                // Check if s[j...i] is palindrome
                if (s.charAt(i) == s.charAt(j) && (i - j <= 2 || isPal[j + 1][i - 1])) {
                    isPal[j][i] = true;

                    if (j == 0) {
                        dp[i] = 0; // Poora s[0...i] palindrome hai, koi cut nahi chahiye
                    } else {
                        // Cut lagao s[j-1] ke baad
                        dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                    }
                }
            }
        }

        return dp[n - 1];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/palindromic-patitioning4845/1)