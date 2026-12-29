# Matrix Boundary Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a matrix **mat[][]**. Return the boundary traversal on the matrix in a clockwise manner starting from the first row of the matrix. **Examples:** 

```
Input: mat[][] = [[1, 2, 3, 4], [5, 6, 7, 8], [9, 10, 11, 12], [13, 14, 15,16]]
Output: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]
Explanation: The boundary traversal is: [1, 2, 3, 4, 8, 12, 16, 15, 14, 13, 9, 5]

``` ```
Input:mat[][] = [[12, 11, 10, 9], [8, 7, 6, 5], [4, 3, 2, 1]]
Output: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
Explanation: The boundary traversal is: [12, 11, 10, 9, 5, 1, 2, 3, 4, 8]
``` ```
Input:mat[][] = [[12, 11], [4, 3]] 
Output: [12, 11, 3, 4]
Explanation: The boundary traversal is: [12, 11, 3, 4]

```

## Solution

**Language:** Java  
**Runtime:** 2.69 s  
**Memory:** N/A  
**Submitted:** 2026-12-29T11:56:51.329Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = mat.length;
        int m = mat[0].length;

        // Edge Case 1: Sirf ek row ho
        if (n == 1) {
            for (int j = 0; j < m; j++) {
                ans.add(mat[0][j]);
            }
            return ans;
        }

        // Edge Case 2: Sirf ek column ho
        if (m == 1) {
            for (int i = 0; i < n; i++) {
                ans.add(mat[i][0]);
            }
            return ans;
        }

        // 1. Top row (left se right)
        for (int j = 0; j < m; j++) {
            ans.add(mat[0][j]);
        }

        // 2. Right column (top+1 se bottom)
        for (int i = 1; i < n; i++) {
            ans.add(mat[i][m - 1]);
        }

        // 3. Bottom row (right-1 se left)
        for (int j = m - 2; j >= 0; j--) {
            ans.add(mat[n - 1][j]);
        }

        // 4. Left column (bottom-1 se top+1)
        for (int i = n - 2; i >= 1; i--) {
            ans.add(mat[i][0]);
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/boundary-traversal-of-matrix-1587115620/1)