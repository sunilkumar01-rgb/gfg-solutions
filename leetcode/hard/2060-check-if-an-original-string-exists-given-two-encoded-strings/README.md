# Check if an Original String Exists Given Two Encoded Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

An original string, consisting of lowercase English letters, can be encoded by the following steps:

- Arbitrarily **split** it into a **sequence** of some number of **non-empty** substrings.
- Arbitrarily choose some elements (possibly none) of the sequence, and **replace** each with **its length** (as a numeric string).
- **Concatenate** the sequence as the encoded string.

For example, **one way** to encode an original string `"abcdefghijklmnop"` might be:

- Split it as a sequence: `["ab", "cdefghijklmn", "o", "p"]`.
- Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes `["ab", "12", "1", "p"]`.
- Concatenate the elements of the sequence to get the encoded string: `"ab121p"`.

Given two encoded strings `s1` and `s2`, consisting of lowercase English letters and digits `1-9` (inclusive), return `true` *if there exists an original string that could be encoded as **both*** `s1` *and* `s2` *. Otherwise, return* `false`.

 **Note** : The test cases are generated such that the number of consecutive digits in `s1` and `s2` does not exceed `3`.

 

Original
Java
 **Example 1:** 

```
Input: s1 = "internationalization", s2 = "i18n"
Output: true
Explanation: It is possible that "internationalization" was the original string.
- "internationalization" 
  -> Split: ["internationalization"]
  -> Do not replace any element
  -> Concatenate: "internationalization", which is s1.
- "internationalization"
  -> Split: ["i", "nternationalizatio", "n"]
  -> Replace: ["i", "18", "n"]
  -> Concatenate: "i18n", which is s2

```

 **Example 2:** 

```
Input: s1 = "l123e", s2 = "44"
Output: true
Explanation: It is possible that "leetcode" was the original string.
- "leetcode" 
  -> Split: ["l", "e", "et", "cod", "e"]
  -> Replace: ["l", "1", "2", "3", "e"]
  -> Concatenate: "l123e", which is s1.
- "leetcode" 
  -> Split: ["leet", "code"]
  -> Replace: ["4", "4"]
  -> Concatenate: "44", which is s2.

```

 **Example 3:** 

```
Input: s1 = "a5b", s2 = "c5b"
Output: false
Explanation: It is impossible.
- The original string encoded as s1 must start with the letter 'a'.
- The original string encoded as s2 must start with the letter 'c'.

```

 

 **Constraints:** 

- `1 <= s1.length, s2.length <= 40`
- `s1` and `s2` consist of digits `1-9` (inclusive), and lowercase English letters only.
- The number of consecutive digits in `s1` and `s2` does not exceed `3`.

## Solution

**Language:** Java  
**Runtime:** 161 ms (beats 67.86%)  
**Memory:** 282.7 MB (beats 32.14%)  
**Submitted:** 2026-12-21T17:54:37.849Z  

```java
class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        
        // Max possible difference is around 999, so offset diff by 1000 (range 0..2000)
        this.memo = new Boolean[n1 + 1][n2 + 1][2001];
        
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> parse 1 to 3 consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse 1 to 3 consecutive digits
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: s1 has remaining wildcard length (diff > 0) and s2[j] is a letter
        else if (diff > 0 && j < n2) {
            res = dfs(i, j + 1, diff - 1);
        }
        // Case 4: s2 has remaining wildcard length (diff < 0) and s1[i] is a letter
        else if (diff < 0 && i < n1) {
            res = dfs(i + 1, j, diff + 1);
        }
        // Case 5: diff == 0 and both are letters -> they must match
        else if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
            res = dfs(i + 1, j + 1, 0);
        }

        return memo[i][j][diff + 1000] = res;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)