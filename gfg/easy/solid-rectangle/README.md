# Solid Rectangle

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers  **n**  and  **m**, print a solid rectangle pattern of n rows and m columns using the " *" character.

 **Examples:** 

```
Input: n = 3, m = 5
Output:
 ** ** *
 ** ** *
 ** ** *
Explanation: A solid rectangle with 3 rows and 5 columns.
``` ```
Input: n = 4, m = 2
Output:
 ** 
 ** 
 ** 
 ** 
Explanation: A solid rectangle with 4 rows and 2 columns.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T17:52:08.878Z  

```java
class Solution {
    public void printSolidRectangle(int n, int m) {
        // Outer loop for each row (1 to n)
        for (int i = 0; i < n; i++) {
            // Inner loop for each column (1 to m)
            for (int j = 0; j < m; j++) {
                System.out.print("* ");
            }
            // Move to the next line after printing one full row
            System.out.println();
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/solid-rectangle/1)