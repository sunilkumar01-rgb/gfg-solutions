# Maximum Product of Word Lengths

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string array `words`, return *the maximum value of* `length(word[i]) *length(word[j])`* where the two words do not share common letters*. If no such two words exist, return `0`.

 

Original
Java
 **Example 1:** 

```
Input: words = ["abcw","baz","foo","bar","xtfn","abcdef"]
Output: 16
Explanation: The two words can be "abcw", "xtfn".

```

 **Example 2:** 

```
Input: words = ["a","ab","abc","d","cd","bcd","abcd"]
Output: 4
Explanation: The two words can be "ab", "cd".

```

 **Example 3:** 

```
Input: words = ["a","aa","aaa","aaaa"]
Output: 0
Explanation: No such pair of words.

```

 

 **Constraints:** 

- `2 <= words.length <= 1000`
- `1 <= words[i].length <= 1000`
- `words[i]` consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 99.37%)  
**Memory:** 49.2 MB (beats 27.42%)  
**Submitted:** 2026-12-30T16:56:57.501Z  

```java
class Solution {
    public int maxProduct(String[] words) {
        int n = words.length;
        int[] masks = new int[n];
        int[] lens = new int[n];

        for (int i = 0; i < n; i++) {
            int mask = 0;
            for (char c : words[i].toCharArray()) {
                mask |= (1 << (c - 'a'));
            }
            masks[i] = mask;
            lens[i] = words[i].length();
        }

        int maxProd = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    maxProd = Math.max(maxProd, lens[i] * lens[j]);
                }
            }
        }
        return maxProd;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-word-lengths/)