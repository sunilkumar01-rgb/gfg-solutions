# Check if Every Row and Column Contains All Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

An `n x n` matrix is  **valid**  if every row and every column contains  **all**  the integers from `1` to `n` (**inclusive**).

Given an `n x n` integer matrix `matrix`, return `true`  *if the matrix is  **valid**.*  Otherwise, return `false`.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[1,2,3],[3,1,2],[2,3,1]]
Output: true
Explanation: In this case, n = 3, and every row and column contains the numbers 1, 2, and 3.
Hence, we return true.

```

 **Example 2:** 

```
Input: matrix = [[1,1,1],[1,2,3],[1,2,3]]
Output: false
Explanation: In this case, n = 3, but the first row and the first column do not contain the numbers 2 or 3.
Hence, we return false.

```

 

 **Constraints:** 

- n == matrix.length == matrix[i].length
- 1 <= n <= 100
- 1 <= matrix[i][j] <= n

## Solution

**Language:** Java  
**Runtime:** 27 ms (beats 32.04%)  
**Memory:** 47.4 MB (beats 75.30%)  
**Submitted:** 2026-12-12T16:53:39.230Z  

```java
import java.util.HashSet;

class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;
        
        // Har row check karo
        for (int i = 0; i < n; i++) {
            HashSet<Integer> rowSet = new HashSet<>();
            HashSet<Integer> colSet = new HashSet<>();
            
            for (int j = 0; j < n; j++) {
                rowSet.add(matrix[i][j]);
                colSet.add(matrix[j][i]);
            }
            
            if (rowSet.size() != n || colSet.size() != n) {
                return false;
            }
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/)