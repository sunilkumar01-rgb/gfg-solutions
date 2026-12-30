# Toeplitz Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix **mat[][]**, determine whether it is a Toeplitz matrix or not.

A Toeplitz matrix (also known as a diagonal-constant matrix) is a matrix in which every descending diagonal from left to right contains the same element.

 **Examples:** 

```
Input: mat[][] = [[6, 7, 8], [4, 6, 7], [1, 4, 6]]
Output: true
Explanation: The matrix is Toeplitz because every diagonal from top-left to bottom-right has the same elements. 
For example, the main diagonal is 6 → 6 → 6, and other diagonals like 7 -> 7 and 4 -> 4 are also constant. 
``` ```
Input: mat[][] = [[6, 3, 8], [4, 9, 7], [1, 4, 6]]
Output: false
Explanation: The primary diagonal elements of the given matrix are [6, 9, 6]. As the diagonal elements are not same, it is not Toeplitz.
```

## Solution

**Language:** Java  
**Runtime:** 0.18 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:46:06.271Z  

```java
class Solution {
    public boolean isToeplitz(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (mat[i][j] != mat[i - 1][j - 1]) {
                    return false;
                }
            }
        }
        return true;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/toeplitz-matrix/1)