# Matrix Zig Zag Diagonal Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a square matrix **mat[][]**, find its diagonal pattern, where the elements are arranged linearly by traversing the matrix diagonally, as illustrated in the examples below.

 **Examples:** 

```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [1, 2, 4, 7, 5, 3, 6, 8, 9]
Explanation: 
Start from 1. 
Then from upward to downward diagonally i.e. 2 and 4.
Then from downward to upward diagonally i.e 7, 5, 3.
Then from up to down diagonally i.e 6, 8.
Then down to up i.e. end at 9.

``` ```
Input: mat[][] = [[1, 2, 3, 10], [4, 5, 6, 11], [7, 8, 9, 12], [13, 14, 15, 16]]
Output: [1, 2, 4, 7, 5, 3, 10, 6, 8, 13, 14, 9, 11, 12, 15, 16]
Explanation: Start from 1.
Then from upward to downward diagonally i.e. 2 and 4.
Then from downward to upward diagonally i.e 7, 5, 3.
Then from upward to downward diagonally i.e. 10 6 8 13.
Then from downward to upward diagonally i.e 14 9 11.
Then from upward to downward diagonally i.e. 12 15 then end at 16.

```

## Solution

**Language:** Java  
**Runtime:** 3.45 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:46:51.496Z  

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> matrixDiagonally(int[][] mat) {
        int n = mat.length;
        List<Integer> ans = new ArrayList<>(n * n);

        for (int d = 0; d <= 2 * (n - 1); d++) {
            int startRow = Math.max(0, d - (n - 1));
            int endRow = Math.min(n - 1, d);

            if (d % 2 == 1) {
                // Up-right se down-left
                for (int i = startRow; i <= endRow; i++) {
                    ans.add(mat[i][d - i]);
                }
            } else {
                // Down-left se up-right
                for (int i = endRow; i >= startRow; i--) {
                    ans.add(mat[i][d - i]);
                }
            }
        }
        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-matrix-in-diagonal-pattern/1)