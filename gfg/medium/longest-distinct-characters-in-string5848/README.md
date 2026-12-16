# Longest Substring with Distinct Characters

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s**, find the length of the longest substring with all distinct characters. 

 **Examples:** 

```
Input: s = "geeksforgeeks"
Output: 7
Explanation: "eksforg" is the longest substring with all distinct characters.

```

```
Input: s = "aaa"
Output: 1
Explanation: "a" is the longest substring with all distinct characters.

```

```
Input: s = "abcdefabcbb"
Output: 6
Explanation: The longest substring with all distinct characters is "abcdef", which has a length of 6.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-16T17:49:01.843Z  

```java
import java.util.Arrays;

class Solution {
    public int longestUniqueSubstr(String s) {
        int n = s.length();

        // Stores the last seen index of every ASCII character
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);

        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            char ch = s.charAt(right);

            // If character was seen inside the current window, move 'left' past it
            if (lastIndex[ch] >= left) {
                left = lastIndex[ch] + 1;
            }

            // Update the character's latest index
            lastIndex[ch] = right;

            // Calculate current window length and update maxLen
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1)