# Closest to n and Divisible by m

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers **n** and **m** (m != 0), find the number closest to n that is divisible by m. If there is more than one such number, return the one with the maximum absolute value.

 **Examples :** 

```
Input: n = 13, m = 4
Output: 12
Explanation: 12 is the Closest Number to 13 which is divisible by 4.
``` ```
Input: n = -15, m = 6
Output: -18
Explanation: Both -12 and -18 are closest to -15 and divisible by 6, but -18 has the maximum absolute value. So, output is -18.
```

## Solution

**Language:** Java  
**Runtime:** 0.08 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T17:50:56.952Z  

```java
class Solution {
    static int closestNumber(int n, int m) {
        int q = n / m;

        // 1. First candidate multiple of m (closer to zero)
        int n1 = m * q;

        // 2. Second candidate multiple of m (cast to long to avoid int overflow)
        int n2 = ((long) n * m) > 0 ? (m * (q + 1)) : (m * (q - 1));

        // 3. Return the candidate closer to n (on a tie, n2 has larger absolute value)
        if (Math.abs(n - n1) < Math.abs(n - n2)) {
            return n1;
        } else {
            return n2;
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/closest-number5728/1)