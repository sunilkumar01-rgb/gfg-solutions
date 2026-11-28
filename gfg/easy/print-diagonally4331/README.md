# Matrix Diagonal Traversal

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Give a square matrix  **mat[][]**, return all the elements of its anti-diagonals from top to bottom.

 **Examples :** 

```
Input: mat[][] = [[1, 2], [3, 4]]
Output: [1, 2, 3, 4]
Explanation: 

```

```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
Output: [1, 2, 4, 3, 5, 7, 6, 8, 9]
Explanation: 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T17:08:25.773Z  

```java
import java.util.ArrayList;

class Solution {
    static ArrayList<Integer> diagView(int mat[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = mat.length;

        // Upper triangle (including main diagonal)
        for (int col = 0; col < n; col++) {
            int i = 0, j = col;
            while (i < n && j >= 0) {
                ans.add(mat[i][j]);
                i++;
                j--;
            }
        }

        // Lower triangle
        for (int row = 1; row < n; row++) {
            int i = row, j = n - 1;
            while (i < n && j >= 0) {
                ans.add(mat[i][j]);
                i++;
                j--;
            }
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-diagonally4331/1)