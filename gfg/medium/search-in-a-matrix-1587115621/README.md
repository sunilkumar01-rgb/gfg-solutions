# Search in Sorted Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a strictly sorted 2D matrix **mat[][]** and a number  **x.** Find whether the number **x** is present in the matrix or not. In a strictly sorted matrix, each row is sorted in strictly increasing order, and the first element of the **i** th row (**i** !=0) is greater than the last element of the (**i-1**)th row. **Examples:** 

```
Input: mat[][] = [[1, 5, 9], [14, 20, 21], [30, 34, 43]], x = 14
Output: true
Explanation: 14 is present in the matrix, so output is true.

``` ```
Input: mat[][] = [[1, 5, 9, 11], [14, 20, 21, 26], [30, 34, 43, 50]], x = 42
Output: false
Explanation: 42 is not present in the matrix.

``` ```
Input: mat[][] = [[87, 96, 99], [101, 103, 111]], x = 101
Output: true
Explanation: 101 is present in the matrix.
```

## Solution

**Language:** Java  
**Runtime:** 0.58 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T17:20:16.540Z  

```java
class Solution {
    public boolean searchMatrix(int[][] mat, int x) {
        int n = mat.length;
        int m = mat[0].length;
        int low = 0, high = n * m - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int val = mat[mid / m][mid % m];

            if (val == x) return true;
            else if (val < x) low = mid + 1;
            else high = mid - 1;
        }
        return false;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/search-in-a-matrix-1587115621/1)