# Max Sum of Rectangle No Larger Than K

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an `m x n` matrix `matrix` and an integer `k`, return *the max sum of a rectangle in the matrix such that its sum is no larger than* `k`.

It is **guaranteed** that there will be a rectangle with a sum no larger than `k`.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[1,0,1],[0,-2,3]], k = 2
Output: 2
Explanation: Because the sum of the blue rectangle [[0, 1], [-2, 3]] is 2, and 2 is the max number no larger than k (k = 2).

```

 **Example 2:** 

```
Input: matrix = [[2,2,-1]], k = 3
Output: 3

```

 

 **Constraints:** 

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 100`
- `-100 <= matrix[i][j] <= 100`
- `-105 <= k <= 105`

 

 **Follow up:** What if the number of rows is much larger than the number of columns?

## Solution

**Language:** Java  
**Runtime:** 376 ms (beats 10.64%)  
**Memory:** 47.1 MB (beats 5.32%)  
**Submitted:** 2027-01-02T17:16:05.495Z  

```java
import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] rowSum = new int[rows];
            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) {
                    rowSum[r] += matrix[r][right];
                }

                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int currSum = 0;

                for (int sum : rowSum) {
                    currSum += sum;
                    Integer target = set.ceiling(currSum - k);
                    if (target != null) {
                        maxSum = Math.max(maxSum, currSum - target);
                    }
                    set.add(currSum);
                }
            }
        }
        return maxSum;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/max-sum-of-rectangle-no-larger-than-k/)