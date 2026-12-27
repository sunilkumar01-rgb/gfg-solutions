# Remove Occurrences in String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s** and a character **c**, the task is to remove all occurrences of the given character from the string.

 **Examples:** 

```
Input: s = "geeksforgeeks", c = 'e'
Output: s = "gksforgks"
Explanation: All four occurrences of 'e' are removed from the string.
``` ```
Input: s = "geeksforgeeks", c = 'g'
Output: s = "eeksforeeks"
Explanation: Both occurrences of 'g' are removed from the string.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T10:16:17.768Z  

```java
class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        int idx = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != c) {
                s.setCharAt(idx++, ch);
            }
        }

        s.setLength(idx);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-all-occurrences-of-a-character-in-a-string/1)