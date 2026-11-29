# Search in a Row-Column Sorted

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a 2D integer matrix  **mat[][]**, where every row and column is sorted in increasing order and a number  **x**, return  **true** if the element  **x**  is present in the matrix. Otherwise, return  **false**.

 **Examples:** 

```
Input: mat[][] = [[3, 30, 38], [20, 52, 54], [35, 60, 69]], x = 62
Output: false
Explanation: 62 is not present in the matrix, so output is false.

```

```
Input: mat[][] = [[18, 21, 27],  [38, 55, 67]], x = 55
Output: true
Explanation: 55 is present in the matrix.
```

```
Input: mat[][] = [[1, 2, 3], [4, 5, 6], [7, 8, 9]], x = 3
Output: true
Explanation: 3 is present in the matrix.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T17:12:17.890Z  

```java
class Solution {
    public static boolean matSearch(int mat[][], int x) {
        int n = mat.length;
        int m = mat[0].length;

        int i = 0, j = m - 1; // Top-Right corner se start karo

        while (i < n && j >= 0) {
            if (mat[i][j] == x) {
                return true;
            } else if (mat[i][j] > x) {
                j--; // Left jao (kyunki left me chhote elements hain)
            } else {
                i++; // Neeche jao (kyunki neeche bade elements hain)
            }
        }

        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-in-a-matrix17201720/1)