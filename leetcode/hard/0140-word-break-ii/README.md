# Word Break II

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string `s` and a dictionary of strings `wordDict`, add spaces in `s` to construct a sentence where each word is a valid dictionary word. Return all such possible sentences in **any order**.

 **Note** that the same word in the dictionary may be reused multiple times in the segmentation.

 

Original
Java
 **Example 1:** 

```
Input: s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
Output: ["cats and dog","cat sand dog"]

```

 **Example 2:** 

```
Input: s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
Output: ["pine apple pen apple","pineapple pen apple","pine applepen apple"]
Explanation: Note that you are allowed to reuse a dictionary word.

```

 **Example 3:** 

```
Input: s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
Output: []

```

 

 **Constraints:** 

- `1 <= s.length <= 20`
- `1 <= wordDict.length <= 1000`
- `1 <= wordDict[i].length <= 10`
- `s` and `wordDict[i]` consist of only lowercase English letters.
- All the strings of `wordDict` are **unique**.
- Input is generated in a way that the length of the answer doesn't exceed 105.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 63.22%)  
**Memory:** 48.2 MB (beats 16.96%)  
**Submitted:** 2026-12-21T17:57:13.222Z  

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, memo);
    }

    private List<String> dfs(String s, int start, Set<String> dict, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> sentences = new ArrayList<>();

        // Base case: reached the end of the string
        if (start == s.length()) {
            sentences.add("");
            return sentences;
        }

        // Try every possible prefix substring s[start ... end - 1]
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (dict.contains(word)) {
                List<String> subSentences = dfs(s, end, dict, memo);
                for (String sub : subSentences) {
                    sentences.add(sub.isEmpty() ? word : word + " " + sub);
                }
            }
        }

        memo.put(start, sentences);
        return sentences;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/word-break-ii/)