# Butterfly Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**, print Butterfly pattern using **'*'** character **.** The pattern contains **2n - 1 rows**, with the upper half expanding from 1 to n stars on each side and the lower half contracting from n - 1 to 1 star on each side, with spaces separating the two halves.

 **Examples:** 

```
Input: n = 4
Output:
 **  
   
 * * 
  *** 
 * * 
   
 **  
Explanation: The pattern contains 7 rows, expanding from 1 to 4 stars on each side and then contracting symmetrically.
``` ```
Input: n = 5 
Output: 
 **  
   
 * * 
      
    * 
      
 * * 
   
 ** 
Explanation: The pattern contains 9 rows, expanding from 1 to 5 stars on each side and then contracting symmetrically.
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T09:59:20.589Z  

```java
class Solution {
    public void printButterflyPattern(int n) {
        // 1. Upper half (rows 1 to n - 1)
        for (int i = 1; i < n; i++) {
            printRow(n, i);
        }

        // 2. Middle row (all 2n - 1 stars)
        for (int j = 1; j <= 2 * n - 1; j++) {
            System.out.print("*");
        }
        System.out.println();

        // 3. Lower half (rows n - 1 down to 1)
        for (int i = n - 1; i >= 1; i--) {
            printRow(n, i);
        }
    }

    private void printRow(int n, int i) {
        // Left wing stars
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        // Middle spaces: 2 * (n - i) - 1
        for (int j = 1; j <= 2 * (n - i) - 1; j++) {
            System.out.print(" ");
        }
        // Right wing stars
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/butterfly-pattern/1)