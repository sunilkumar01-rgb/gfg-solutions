# Palindrome Pairs

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a **0-indexed** array of **unique** strings `words`.

A **palindrome pair** is a pair of integers `(i, j)` such that:

- `0 <= i, j < words.length`,
- `i != j`, and
- `words[i] + words[j]` (the concatenation of the two strings) is a palindrome.

Return *an array of all the **palindrome pairs** of* `words`.

You must write an algorithm with `O(sum of words[i].length)` runtime complexity.

 

Original
Java
 **Example 1:** 

```
Input: words = ["abcd","dcba","lls","s","sssll"]
Output: [[0,1],[1,0],[3,2],[2,4]]
Explanation: The palindromes are ["abcddcba","dcbaabcd","slls","llssssll"]

```

 **Example 2:** 

```
Input: words = ["bat","tab","cat"]
Output: [[0,1],[1,0]]
Explanation: The palindromes are ["battab","tabbat"]

```

 **Example 3:** 

```
Input: words = ["a",""]
Output: [[0,1],[1,0]]
Explanation: The palindromes are ["a","a"]

```

 

 **Constraints:** 

- `1 <= words.length <= 5000`
- `0 <= words[i].length <= 300`
- `words[i]` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 1368 ms (beats 32.88%)  
**Memory:** 60.5 MB (beats 53.42%)  
**Submitted:** 2026-12-31T08:53:11.822Z  

```java
import java.util.*;

class Solution {
    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> res = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            map.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            for (int cut = 0; cut <= w.length(); cut++) {
                String left = w.substring(0, cut);
                String right = w.substring(cut);

                if (isPalindrome(left)) {
                    String revRight = new StringBuilder(right).reverse().toString();
                    Integer idx = map.get(revRight);
                    if (idx != null && idx != i) {
                        res.add(Arrays.asList(idx, i));
                    }
                }

                if (cut != w.length() && isPalindrome(right)) {
                    String revLeft = new StringBuilder(left).reverse().toString();
                    Integer idx = map.get(revLeft);
                    if (idx != null && idx != i) {
                        res.add(Arrays.asList(i, idx));
                    }
                }
            }
        }
        return res;
    }

    private boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/palindrome-pairs/)