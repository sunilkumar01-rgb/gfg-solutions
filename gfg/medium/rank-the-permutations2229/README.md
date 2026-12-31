# Rank The Permutations

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s** consisting of **distinct**  lowercase characters, determine its rank among all its permutations when those are arranged in lexicographically sorted order.

 **Note:** The  **rank**  of a string is its position (starting from 1) in the sorted list of all its permutations.

 **Examples:** 

```
Input: s = "abc"
Output: 1
Explanation: All permutations of "abc" arranged in lexicographical order are: [abc, acb, bac, bca, cab, cba]. Since "abc" appears first in this list, its rank is 1.

``` ```
Input: s = "cba"
Output: 6
Explanation: All permutations of "cba" arranged in lexicographical order are: [abc, acb, bac, bca, cab, cba]. Since "cba" appears at the 6th position in this list, its rank is 6.
``` ```
Input: s = "string"
Output: 598
Explanation: If all permutations of "string" are arranged in lexicographical order, then "string" appears at the 598th position in the list. Therefore, its rank is 598.
```

## Solution

**Language:** Java  
**Runtime:** 0.07 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T08:46:18.737Z  

```java
class Solution {
    public long findRank(String s) {
        int n = s.length();
        long[] fact = new long[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) {
            fact[i] = fact[i - 1] * i;
        }

        long rank = 1;
        for (int i = 0; i < n; i++) {
            int smaller = 0;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(j) < s.charAt(i)) {
                    smaller++;
                }
            }
            rank += smaller * fact[n - 1 - i];
        }
        return rank;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rank-the-permutations2229/1)