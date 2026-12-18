# Search Pattern (Rabin-Karp Algorithm)

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given two strings:

-

A  **`text`**  string in which you want to search.

-

A ` **pattern** ` string that you are looking for within the  **`text`**.

Return all **positions** (0-based indexing) where the ` **pattern** ` occurs as a substring in the  **`text`**.

 **Note:** If the pattern does not occur in text, return an empty list.

 **Examples:** 

```
Input: text = "geeksforgeeks", pattern = "geek"
Output: [0, 8]
Explanation: The string "geek" occurs twice in text, one starts at index 0 and the other at index 8.
``` ```
Input: text = "aabaacaadaabaaba", pattern = "aaba"
Output: [0, 9, 12]
Explanation: 

```

 **Constraints:** 1 ≤ text.size() ≤ 106 1 ≤ pattern.size() ≤ text.size() Both the strings consist of lowercase English alphabets.

## Solution

**Language:** Java  
**Runtime:** 0.75 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T17:21:08.479Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rabinKarp(String text, String pattern) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        if (m > n) {
            return result;
        }

        long base = 31L;
        long mod = 1_000_000_007L;

        // 1. Precompute h = (base^(m - 1)) % mod
        long h = 1L;
        for (int i = 0; i < m - 1; i++) {
            h = (h * base) % mod;
        }

        // 2. Compute initial hashes for pattern and the first window of text
        long patHash = 0L;
        long txtHash = 0L;
        for (int i = 0; i < m; i++) {
            patHash = (patHash * base + (pattern.charAt(i) - 'a' + 1)) % mod;
            txtHash = (txtHash * base + (text.charAt(i) - 'a' + 1)) % mod;
        }

        // 3. Slide the window over text from index 0 to n - m
        for (int i = 0; i <= n - m; i++) {
            // If hashes match, verify characters to handle potential collisions
            if (patHash == txtHash && matches(text, pattern, i)) {
                result.add(i);
            }

            // Calculate rolling hash for the next window [i + 1 ... i + m]
            if (i < n - m) {
                long leadingVal = (text.charAt(i) - 'a' + 1) * h % mod;
                long trailingVal = text.charAt(i + m) - 'a' + 1;

                txtHash = (txtHash - leadingVal + mod) % mod;
                txtHash = (txtHash * base + trailingVal) % mod;
            }
        }

        return result;
    }

    private boolean matches(String text, String pattern, int start) {
        int m = pattern.length();
        for (int j = 0; j < m; j++) {
            if (text.charAt(start + j) != pattern.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}


```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-pattern-rabin-karp-algorithm--141631/1)