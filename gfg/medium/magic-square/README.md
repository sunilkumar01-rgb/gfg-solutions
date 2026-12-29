# Magic Square

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **n *n** matrix  **mat[][]**, check whether the matrix is a magic square or not.  A Magic Square is a n x n matrix of distinct elements from 1 to n* n where the sum of any row, column, or diagonal is always equal. 

 **Examples:** 

```
Input: mat[][] = [[2, 7, 6], 
                 [9, 5, 1], 
                 [4, 3, 8]]
Output: true
Explanation: Sum of rows, columns, and diagonals are all equal to 15. 
``` ```
Input: mat[][] = [[1, 2], 
                 [3, 4]]
Output: false
Explanation: Sum of all rows and columns are not same.
``` ```
Input: mat[][] = [[1, 1, 1], 
                 [1, 1, 1],
                 [1, 1, 1]]
Output: false
Explanation: All sums are same but all elements from 1 to n2 are not present.
```

## Solution

**Language:** Java  
**Runtime:** 0.61 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T11:54:07.905Z  

```java
class Solution {
    public boolean magicSquare(int[][] mat) {
        int n = mat.length;
        long maxVal = (long) n * n;
        boolean[] seen = new boolean[n * n + 1];

        // 1. Check karein ki 1 se n^2 tak saare elements distinct aur present hain
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = mat[i][j];
                if (val < 1 || val > maxVal || seen[val]) {
                    return false;
                }
                seen[val] = true;
            }
        }

        // 2. Pehli row ka sum targetSum set karein
        long targetSum = 0;
        for (int j = 0; j < n; j++) {
            targetSum += mat[0][j];
        }

        // 3. Saari rows aur columns ka sum check karein
        for (int i = 0; i < n; i++) {
            long rowSum = 0;
            long colSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += mat[i][j];
                colSum += mat[j][i];
            }
            if (rowSum != targetSum || colSum != targetSum) {
                return false;
            }
        }

        // 4. Dono diagonals ka sum check karein
        long diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += mat[i][i];
            diag2 += mat[i][n - 1 - i];
        }

        return diag1 == targetSum && diag2 == targetSum;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/magic-square/1)