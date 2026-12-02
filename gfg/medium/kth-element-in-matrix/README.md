# Kth Smallest in Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a square matrix  **mat[][]**, where each row and column is sorted in non-decreasing order. Find the  **kth**  smallest element in the matrix.

 **Examples:** 

```
Input: mat[][] = [[16, 28, 60, 64], [22, 41, 63, 91], [27, 50, 87, 93], [36, 78, 87, 94]], k = 3
Output: 27
Explanation: 27 is the 3rd smallest element.
```

```
Input: mat[][] = [[10, 20, 30, 40], [15, 25, 35, 45], [24, 29, 37, 48], [32, 33, 39, 50]], k = 7
Output: 30
Explanation: 30 is the 7th smallest element.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T17:24:07.512Z  

```java
class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int n = mat.length;
        int low = mat[0][0], high = mat[n - 1][n - 1];

        // Binary Search on Answer
        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = 0;
            int j = n - 1;

            // Har row me count karo kitne elements mid se chhote/barabar hain
            for (int i = 0; i < n; i++) {
                while (j >= 0 && mat[i][j] > mid) {
                    j--;
                }
                count += (j + 1);
            }

            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kth-element-in-matrix/1)