# Matrix Row-Column Swaps

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers **n** and **m**, representing the number of rows and columns of a grid, respectively, initially fill the grid with integers from 1 to n × m in row-major order (left to right, top to bottom).

You are also given a 2D array queries[][], where each query contains three integers [type, a, b] representing one of the following operations:

- Type 1: Swap the entire a-th row with the b-th row.
- Type 2: Swap the entire a-th column with the b-th column.
- Type 3: Find the value at position (a, b) in the current grid.

Process all queries in the given order and return an array containing the results of all type 3 queries.

 **Note:** All row and column indices are 0-based.

 **Examples:** 

```
Input: n = 3, m = 3, queries[][] = [[1, 0, 1], [3, 0, 0], [3, 1, 0], [2, 0, 1], [3, 0, 0], [3, 1, 0]]  
Output: [4, 1, 5, 2]
Explanation:Initially, the grid is:
   
[1, 0, 1]: Swap rows 0 and 1. The grid becomes [[4, 5, 6], [1, 2, 3], [7, 8, 9]].
[3, 0, 0]: The value at position (0, 0) is 4.
[3, 1, 0]: The value at position (1, 0) is 1.
[2, 0, 1]: Swap columns 0 and 1. The grid becomes [[5, 4, 6], [2, 1, 3], [8, 7, 9]].
[3, 0, 0]: The value at position (0, 0) is 5.
[3, 1, 0]: The value at position (1, 0) is 2.

Therefore, the output is [4, 1, 5, 2].

``` ```
Input: n = 2, m = 3, queries[][] = [[2, 0, 2], [3, 0, 0], [1, 0, 1], [3, 0, 0]]  
Output: [3, 6]
Explanation: Initially, the grid is:
   
[2, 0, 2]: Swap columns 0 and 2. The grid becomes [[3, 2, 1], [6, 5, 4]].
[3, 0, 0]: The value at position (0, 0) is 3.
[1, 0, 1]: Swap rows 0 and 1. The grid becomes [[6, 5, 4], [3, 2, 1]].
[3, 0, 0]: The value at position (0, 0) is 6.

Therefore, the output is [3, 6].
```

## Solution

**Language:** Java  
**Runtime:** 0.35 s  
**Memory:** N/A  
**Submitted:** 2026-12-30T16:47:19.596Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> solveQueries(int n, int m, int[][] queries) {
        int[] rowMap = new int[n];
        int[] colMap = new int[m];

        for (int i = 0; i < n; i++) rowMap[i] = i;
        for (int j = 0; j < m; j++) colMap[j] = j;

        ArrayList<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int type = q[0];
            int a = q[1];
            int b = q[2];

            if (type == 1) {
                int temp = rowMap[a];
                rowMap[a] = rowMap[b];
                rowMap[b] = temp;
            } else if (type == 2) {
                int temp = colMap[a];
                colMap[a] = colMap[b];
                colMap[b] = temp;
            } else {
                int origR = rowMap[a];
                int origC = colMap[b];
                ans.add(origR * m + origC + 1);
            }
        }

        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/matrix-row-column-swaps/1)