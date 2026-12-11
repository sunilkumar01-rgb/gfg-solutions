# Subsequence After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two strings `s` and `t` consisting of lowercase English letters.

You may choose  **at most**  one index in `s` and replace the character at that index with any lowercase English letter.

Return `true` if it is possible to make `s` a subsequence of `t`; otherwise, return `false`.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "cat", t = "chat"

 **Output:**  true

 **Explanation:** 

- Replace s[1] from 'a' to 'h'. The resulting string is "cht".
- "cht" is a subsequence of "chat" because we can match 'c', 'h', and 't' in order.

 **Example 2:** 

 **Input:**  s = "plane", t = "apple"

 **Output:**  false

 **Explanation:** 

- The characters 'p', 'l', and 'e' can be matched in t, but the remaining characters cannot be matched while preserving the required order.
- Even after replacing any one character in s, it is impossible to make s a subsequence of t.

 

 **Constraints:** 

- 1 <= s.length, t.length <= 105
- s and t consist only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 17 ms (beats 61.76%)  
**Memory:** 47.7 MB (beats 25.00%)  
**Submitted:** 2026-12-11T04:12:37.439Z  

```java
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        // Edge case: if s is longer than t, it can never be a subsequence
        if (m > n) {
            return false;
        }

        // pref[i] = max characters from start of 's' matched in t[0...i-1]
        int[] pref = new int[n + 1];
        int sIdx = 0;
        for (int i = 0; i < n; i++) {
            if (sIdx < m && s.charAt(sIdx) == t.charAt(i)) {
                sIdx++;
            }
            pref[i + 1] = sIdx;
        }

        // Case 1: Already a valid subsequence with 0 replacements
        if (pref[n] == m) {
            return true;
        }

        // suff[i] = max characters from end of 's' matched in t[i...n-1]
        int[] suff = new int[n + 1];
        sIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (sIdx >= 0 && s.charAt(sIdx) == t.charAt(i)) {
                sIdx--;
            }
            suff[i] = (m - 1) - sIdx;
        }

        // Case 2: Try using t[i] to match the 1 replaced character in 's'
        for (int i = 0; i < n; i++) {
            if (pref[i] + 1 + suff[i + 1] >= m) {
                return true;
            }
        }

        return false;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)