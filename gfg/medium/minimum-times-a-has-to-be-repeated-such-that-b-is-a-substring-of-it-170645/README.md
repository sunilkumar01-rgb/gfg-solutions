# Minimum Repeat to Make Substring

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two strings **s1** and **s2**. Return a minimum number of times s1 has to be repeated such that s2 is a substring of it. If s2 can never be a substring then return **-1**.

 **Note:** Both the strings contain only lowercase letters.

 **Examples:** 

```
Input: s1 = "ww", s2 = "www"
Output: 2
Explanation: Repeating s1 two times "wwww", s2 is a substring of it.
``` ```
Input: s1 = "abac", s2 = "cabaca" 
Output: 3 
Explanation: Repeating s1 three times "abacabacabac", s2 is a substring of it. s2 is not a substring of s1 when it is repeated less than 3 times.
``` ```
Input: s1 = "ab", s2 = "cab"
Output: -1
Explanation: No matter how many times we repeat s1, we can't get a string such that s2 is a substring of it.
```

 **Constraints:** 1 ≤ s1.size(), s2.size() ≤ 105

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-17T11:22:53.311Z  

```java
class Solution {
    public int minRepeats(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // Minimum repetitions needed so repeated string length >= m
        int minCount = (m + n - 1) / n;

        // Build LPS array for s2 in O(m) time
        int[] lps = computeLPS(s2);

        // Check with minCount repetitions
        if (kmpSearch(s1, s2, minCount, lps)) {
            return minCount;
        }

        // Check with one extra repetition (minCount + 1) for boundary overlap
        if (kmpSearch(s1, s2, minCount + 1, lps)) {
            return minCount + 1;
        }

        return -1;
    }

    // Searches for s2 inside s1 repeated 'repeats' times using modulo indexing (O(1) extra string space)
    private boolean kmpSearch(String s1, String s2, int repeats, int[] lps) {
        int n = s1.length();
        int m = s2.length();
        long totalLen = (long) n * repeats;

        int i = 0; // pointer for virtual repeated s1
        int j = 0; // pointer for s2

        while (i < totalLen) {
            char ch = s1.charAt(i % n);

            if (ch == s2.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return true; // Full match found
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }

    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-times-a-has-to-be-repeated-such-that-b-is-a-substring-of-it--170645/1)