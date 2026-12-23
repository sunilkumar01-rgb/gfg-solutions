# Substring with Concatenation of All Words

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a string `s` and an array of strings `words`. All the strings of `words` are of **the same length**.

A **concatenated string** is a string that exactly contains all the strings of any permutation of `words` concatenated.

- For example, if `words = ["ab","cd","ef"]`, then `"abcdef"`, `"abefcd"`, `"cdabef"`, `"cdefab"`, `"efabcd"`, and `"efcdab"` are all concatenated strings. `"acdbef"` is not a concatenated string because it is not the concatenation of any permutation of `words`.

Return an array of *the starting indices* of all the concatenated substrings in `s`. You can return the answer in **any order**.

 

Original
Java
 **Example 1:** 

 **Input:** s = "barfoothefoobarman", words = ["foo","bar"]

 **Output:** [0,9]

 **Explanation:** 

The substring starting at 0 is `"barfoo"`. It is the concatenation of `["bar","foo"]` which is a permutation of `words`. The substring starting at 9 is `"foobar"`. It is the concatenation of `["foo","bar"]` which is a permutation of `words`.

 **Example 2:** 

 **Input:** s = "wordgoodgoodgoodbestword", words = ["word","good","best","word"]

 **Output:** []

 **Explanation:** 

There is no concatenated substring.

 **Example 3:** 

 **Input:** s = "barfoofoobarthefoobarman", words = ["bar","foo","the"]

 **Output:** [6,9,12]

 **Explanation:** 

The substring starting at 6 is `"foobarthe"`. It is the concatenation of `["foo","bar","the"]`. The substring starting at 9 is `"barthefoo"`. It is the concatenation of `["bar","the","foo"]`. The substring starting at 12 is `"thefoobar"`. It is the concatenation of `["the","foo","bar"]`.

 

 **Constraints:** 

- `1 <= s.length <= 104`
- `1 <= words.length <= 5000`
- `1 <= words[i].length <= 30`
- `s` and `words[i]` consist of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 12 ms (beats 88.05%)  
**Memory:** 46.8 MB (beats 57.08%)  
**Submitted:** 2026-12-23T16:03:22.769Z  

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s.isEmpty() || words.length == 0) return result;

        int wordLen = words[0].length();
        int wordCount = words.length;
        int n = s.length();

        Map<String, Integer> targetFreq = new HashMap<>();
        for (String w : words) {
            targetFreq.put(w, targetFreq.getOrDefault(w, 0) + 1);
        }

        // Slide window for each alignment offset (0 to wordLen - 1)
        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset;
            int count = 0;
            Map<String, Integer> windowFreq = new HashMap<>();

            for (int right = offset; right + wordLen <= n; right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (targetFreq.containsKey(word)) {
                    windowFreq.put(word, windowFreq.getOrDefault(word, 0) + 1);
                    count++;

                    // Shrink from left if 'word' appears more times than allowed
                    while (windowFreq.get(word) > targetFreq.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        windowFreq.put(leftWord, windowFreq.get(leftWord) - 1);
                        count--;
                        left += wordLen;
                    }

                    // All words matched in exact frequency
                    if (count == wordCount) {
                        result.add(left);
                    }
                } else {
                    // Reset window when an invalid word breaks the chain
                    windowFreq.clear();
                    count = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/substring-with-concatenation-of-all-words/)