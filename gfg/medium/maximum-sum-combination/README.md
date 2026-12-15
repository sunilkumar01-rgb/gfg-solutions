# Maximum Sum Combination

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given two integer arrays  **a[]**  and  **b[]**  of equal size. A sum combination is formed by adding one element from  **a[]**  and one from  **b[]**, using each index pair  **(i, j)**  at most once. Return the top **k maximum** sum combinations, sorted in non-increasing order.

 **Examples:** 

```
Input: a[] = [3, 2], b[] = [1, 4], k = 2
Output: [7, 6]
Explanation: Possible sums: 3 + 1 = 4, 3 + 4 = 7, 2 + 1 = 3, 2 + 4 = 6, Top 2 sums are 7 and 6.

```

```
Input: a[] = [1, 4, 2, 3], b[] = [2, 5, 1, 6], k = 3
Output: [10, 9, 9]
Explanation: The top 3 maximum possible sums are : 4 + 6 = 10, 3 + 6 = 9, and 4 + 5 = 9
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T06:07:33.811Z  

```java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.PriorityQueue;

class Solution {
    public ArrayList<Integer> topKSumPairs(int[] a, int[] b, int k) {
        int n = a.length;
        Arrays.sort(a);
        Arrays.sort(b);

        // Max-Heap storing int[]{sum, indexInA, indexInB}, sorted descending by sum
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((x, y) -> Integer.compare(y[0], x[0]));

        // Track visited index pairs (i, j) using a unique long key: (long) i * n + j
        HashSet<Long> visited = new HashSet<>();

        int last = n - 1;
        maxHeap.offer(new int[]{a[last] + b[last], last, last});
        visited.add((long) last * n + last);

        ArrayList<Integer> result = new ArrayList<>(k);

        while (k > 0 && !maxHeap.isEmpty()) {
            int[] curr = maxHeap.poll();
            int sum = curr[0];
            int i = curr[1];
            int j = curr[2];

            result.add(sum);
            k--;

            // Neighbor 1: (i - 1, j)
            if (i - 1 >= 0) {
                long key1 = (long) (i - 1) * n + j;
                if (!visited.contains(key1)) {
                    visited.add(key1);
                    maxHeap.offer(new int[]{a[i - 1] + b[j], i - 1, j});
                }
            }

            // Neighbor 2: (i, j - 1)
            if (j - 1 >= 0) {
                long key2 = (long) i * n + (j - 1);
                if (!visited.contains(key2)) {
                    visited.add(key2);
                    maxHeap.offer(new int[]{a[i] + b[j - 1], i, j - 1});
                }
            }
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-sum-combination/1)