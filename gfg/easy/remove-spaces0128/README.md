# Remove Spaces

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a string **s**, remove all the spaces from the string and return the modified string.

 **Examples:** 

```
Input: s = "g eeks for ge eks"
Output: "geeksforgeeks"
Explanation: All space characters are removed from the given string while preserving the order of the remaining characters, resulting in the final string "geeksforgeeks".

``` ```
Input: s = "abc d "
Output: "abcd"
Explanation: All space characters are removed from the given string while preserving the order of the remaining characters, resulting in the final string "abcd".
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T10:16:42.762Z  

```java
class Solution {
    public String removeSpaces(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/remove-spaces0128/1)