# Repeated DNA Sequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

The **DNA sequence** is composed of a series of nucleotides abbreviated as `'A'`, `'C'`, `'G'`, and `'T'`.

- For example, `"ACGAATTCCG"` is a **DNA sequence**.

When studying **DNA**, it is useful to identify repeated sequences within the DNA.

Given a string `s` that represents a **DNA sequence**, return all the **`10`-letter-long** sequences (substrings) that occur more than once in a DNA molecule. You may return the answer in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: s = "AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"
Output: ["AAAAACCCCC","CCCCCAAAAA"]

```

 **Example 2:** 

```
Input: s = "AAAAAAAAAAAAA"
Output: ["AAAAAAAAAA"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is either `'A'`, `'C'`, `'G'`, or `'T'`.

## Solution

**Language:** Java  
**Runtime:** 419 ms (beats 91.40%)  
**Memory:** 273.2 MB (beats 18.25%)  
**Submitted:** 2026-12-28T11:56:17.960Z  

```java
import java.util.*;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        Set<String> seen = new HashSet<>();
        Set<String> repeated = new HashSet<>();
        
        for (int i = 0; i + 10 <= s.length(); i++) {
            String sub = s.substring(i, i + 10);
            if (!seen.add(sub)) {
                repeated.add(sub);
            }
        }
        
        return new ArrayList<>(repeated);
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/repeated-dna-sequences/)