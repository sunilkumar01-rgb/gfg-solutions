# Print Hollow Rectangle

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers  **n**  and  **m**, print a hollow rectangle pattern consisting of n rows and m columns using  **'*'** character **.** 

 **Examples:** 

```
Input: n = 3, m = 5
Output:
  *
 ** 
  *
Explanation: It's a hollow rectangle with 3 rows and 5 columns.
``` ```
Input: n = 4, m = 3
Output:
***
 ** 
 **   
***
Explanation: It's a hollow rectangle with 4 rows and 3 columns.
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-22T09:16:46.487Z  

```java
class Solution {
    public void printHollowRect(int n, int m) {
        // Outer loop for n rows
        for (int i = 1; i <= n; i++) {
            // Inner loop for m columns
            for (int j = 1; j <= m; j++) {
                // Print '*' on any of the four outer edges
                if (i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/hollow-rectangle-or-square/1)