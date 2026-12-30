# Set Matrix Zeros

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a 2D matrix **mat[][]**. Modify the matrix such that if **mat[i][j]** is 0, all the elements in the i-th row and j-th column are set to 0.

 **Examples:** 

```
Input: mat[][] = [[1, -1, 1], [-1, 0, 1], [1, -1, 1]]    
Output: [[1, 0, 1], [0, 0, 0], [1, 0, 1]]   
Explanation: mat[1][1] = 0, so all elements in row 1 and column 1 are updated to zeroes.

``` ```
Input: mat[][] = [[0, 1, 2, 0], [1, 2, 6, 2], [1, 3, 1, 8]]     
Output: [[0, 0, 0, 0], [0, 2, 6, 0], [0, 3, 1, 0]]  
Explanation: mat[0][0] and mat[0][3] are 0s, so all elements in row 0, column 0 and column 3 are updated to zeroes.

```

## Solution

**Language:** Java  
**Runtime:** 2.25 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:52:40.972Z  

```java
class Solution {
    public void setMatrixZeroes(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int col0 = 1;

        // 1. First row aur first col mein markers set karein
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0) {
                    mat[i][0] = 0;
                    if (j != 0) {
                        mat[0][j] = 0;
                    } else {
                        col0 = 0;
                    }
                }
            }
        }

        // 2. Inner matrix (1 se n-1, 1 se m-1) ko zero karein
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if (mat[i][0] == 0 || mat[0][j] == 0) {
                    mat[i][j] = 0;
                }
            }
        }

        // 3. First row ko zero karein agar mat[0][0] == 0 hai
        if (mat[0][0] == 0) {
            for (int j = 0; j < m; j++) {
                mat[0][j] = 0;
            }
        }

        // 4. First column ko zero karein agar col0 == 0 hai
        if (col0 == 0) {
            for (int i = 0; i < n; i++) {
                mat[i][0] = 0;
            }
        }
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/set-matrix-zeroes/1)