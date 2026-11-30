# Wildcard Pattern Matching

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings   pat   and   txt   which may be of different sizes, You have to return   true   if the wildcard pattern i.e. pat, matches with txt else return   false .

The wildcard pattern pat can include the characters '  ?  ' and '    *'.

- '?' – matches any single character.
- '*' – matches any sequence of characters (including the empty sequence).

  Note:   The matching should cover the entire txt (not partial txt).

 **Examples:** 

```
Input: txt = "abcde", pat = "a?c*"
Output: true
Explanation: '?' matches with 'b' and '*' matches with "de".

```

```
Input: txt = "baaabab", pat = "a*ab"
Output: false
Explanation: The pattern starts with a, but the text starts with b, so the pattern does not match the text.
```

```
Input: txt = "abc", pat = "*"
Output: true
Explanation: '*' matches with whole text "abc".
```

 **Constraints:** 
1 ≤ txt.size(), pat.size() ≤ 100

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-30T17:33:46.331Z  

```java
class Solution {
    public boolean wildCard(String txt, String pat) {
        int n = txt.length();
        int m = pat.length();
        boolean[][] dp = new boolean[n + 1][m + 1];

        dp[0][0] = true;

        // Pattern me '*' hone par empty string match kar sakti hai
        for (int j = 1; j <= m; j++) {
            if (pat.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (pat.charAt(j - 1) == '?' || txt.charAt(i - 1) == pat.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else if (pat.charAt(j - 1) == '*') {
                    // '*' ya toh empty match kare ya ek character match kare
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                }
            }
        }

        return dp[n][m];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/wildcard-pattern-matching/1)