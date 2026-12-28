# Shortest Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a string `s`. You can convert `s` to a palindrome by adding characters in front of it.

Return *the shortest palindrome you can find by performing this transformation*.

 

Original
Java
 **Example 1:** 

```
Input: s = "aacecaaa"
Output: "aaacecaaa"

```

 **Example 2:** 

```
Input: s = "abcd"
Output: "dcbabcd"

```

 

 **Constraints:** 

- `0 <= s.length <= 5 * 104`
- `s` consists of lowercase English letters only.

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 66.41%)  
**Memory:** 46.7 MB (beats 18.95%)  
**Submitted:** 2026-12-28T11:56:51.480Z  

```java
class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String temp = s + "#" + rev;
        
        int[] lps = new int[temp.length()];
        int len = 0;
        
        for (int i = 1; i < temp.length(); i++) {
            while (len > 0 && temp.charAt(i) != temp.charAt(len)) {
                len = lps[len - 1];
            }
            if (temp.charAt(i) == temp.charAt(len)) {
                len++;
            }
            lps[i] = len;
        }
        
        int palinPrefixLen = lps[temp.length() - 1];
        String suffixToAdd = new StringBuilder(s.substring(palinPrefixLen)).reverse().toString();
        return suffixToAdd + s;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/shortest-palindrome/)