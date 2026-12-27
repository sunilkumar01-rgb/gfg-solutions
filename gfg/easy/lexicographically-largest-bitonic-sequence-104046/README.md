# Lexicographically Largest Bitonic Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given three integers **n**, **l** and **r**, construct the lexicographically largest bitonic sequence of length **n** such that every element lies within the range [l, r] (inclusive).

- A bitonic sequence is a sequence that first strictly increases and then strictly decreases, with exactly one peak element.
- Both the strictly increasing and strictly decreasing parts must contain at least two elements each, including the common peak element.

If no such sequence can be constructed, return [-1].

 **Examples:** 

```
Input: n = 5, l = 3, r = 10
Output: [9, 10, 9, 8, 7]
Explanation: The sequence strictly increases from 9 to 10 and then strictly decreases from 10 to 7. It is the lexicographically largest valid bitonic sequence of length 5 within the given range.
``` ```
Input: n = 7, l = 2, r = 5
Output: [2, 3, 4, 5, 4, 3, 2]
Explanation: The sequence strictly increases from 2 to 5 and then strictly decreases from 5 to 2.
``` ```
Input: n = 6, l = 1, r = 3
Output: [-1]
Explanation: The maximum possible length of a bitonic sequence is 5. Therefore, constructing a sequence of length 6 is not possible.
```

## Solution

**Language:** Java  
**Runtime:** 1.53 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T10:09:54.717Z  

```java
class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long available = (long) r - l + 1;

        // Maximum possible length 2 * (r - l) + 1 ho sakti hai
        if (n > 2 * available - 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        // Decreasing part (including peak 'r') ko jitna lamba ho sake utna rakhein
        // Taaki peak jitna ho sake left mein aaye aur array lexicographically largest bane
        int decLen = (int) Math.min(n - 1, available);
        int incLen = n - decLen; // Peak se pehle wale increasing elements ki ginti

        int idx = 0;

        // 1. Strictly increasing part fill karein: (r - incLen) se (r - 1) tak
        int startInc = r - incLen;
        for (int i = 0; i < incLen; i++) {
            ans[idx++] = startInc + i;
        }

        // 2. Peak 'r' aur strictly decreasing part fill karein
        for (int i = 0; i < decLen; i++) {
            ans[idx++] = r - i;
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/lexicographically-largest-bitonic-sequence--104046/1)