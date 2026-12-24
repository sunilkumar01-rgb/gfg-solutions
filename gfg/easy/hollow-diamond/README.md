# Hollow Diamond

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**. Print Hollow Diamond Pattern with n lines.

 **Note:** There is a space between two adjacent stars (*) in the pattern.

 **Examples:** 

```
Input: n = 3
Output:
    *         
   ** 
 ** 
   ** 
    * 
``` ```
Input: n = 5
Output:
        * 
       ** 
     ** 
   ** 
 ** 
   ** 
     ** 
       ** 
        *
```

## Solution

**Language:** Java  
**Runtime:** 1.01 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T09:57:21.497Z  

```java
class Solution {
    void printPat(int n) {
        // 1. Upper half (rows 1 to n)
        for (int i = 1; i <= n; i++) {
            printRow(n, i);
        }

        // 2. Lower half (rows n - 1 down to 1)
        for (int i = n - 1; i >= 1; i--) {
            printRow(n, i);
        }
    }

    private void printRow(int n, int i) {
        // Print 2 * (n - i) + 1 leading spaces (note the +1 extra space required by GFG)
        for (int s = 1; s <= 2 * (n - i) + 1; s++) {
            System.out.print(" ");
        }

        // Print the left star
        System.out.print("*");

        // For rows other than the top/bottom tip (i > 1), print inner spaces and the right star
        if (i > 1) {
            for (int s = 1; s <= 4 * i - 5; s++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }

        System.out.println();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/hollow-diamond/1)