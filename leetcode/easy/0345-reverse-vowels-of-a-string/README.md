# Reverse Vowels of a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string `s`, reverse only all the vowels in the string and return it.

The vowels are `'a'`, `'e'`, `'i'`, `'o'`, and `'u'`, and they can appear in both lower and upper cases, more than once.

 

Original
Java
 **Example 1:** 

 **Input:** s = "IceCreAm"

 **Output:** "AceCreIm"

 **Explanation:** 

The vowels in `s` are `['I', 'e', 'e', 'A']`. On reversing the vowels, s becomes `"AceCreIm"`.

 **Example 2:** 

 **Input:** s = "leetcode"

 **Output:** "leotcede"

 

 **Constraints:** 

- `1 <= s.length <= 3 * 105`
- `s` consist of **printable ASCII** characters.

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 64.52%)  
**Memory:** 46.2 MB (beats 31.85%)  
**Submitted:** 2026-12-31T08:44:35.326Z  

```java
class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int l = 0, r = arr.length - 1;

        while (l < r) {
            while (l < r && !isVowel(arr[l])) l++;
            while (l < r && !isVowel(arr[r])) r--;
            char temp = arr[l];
            arr[l++] = arr[r];
            arr[r--] = temp;
        }
        return new String(arr);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/reverse-vowels-of-a-string/)