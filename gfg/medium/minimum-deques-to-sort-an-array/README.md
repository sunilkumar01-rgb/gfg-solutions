# Minimum Deques to Sort Array

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]** of distinct integers, find the minimum number of deques required to arrange the elements in increasing order.

- Process the elements from left to right.
- Each element must be inserted at either the front or the back of any existing deque, or into a new empty deque.
- Once inserted, an element cannot be moved or removed.
- After processing all elements, each deque must contain its elements in increasing order.
- The deques can be arranged in some order such that concatenating them gives the sorted array.

 **Examples:** 

```
Input: arr[] = [3, 6, 0, 9, 5, 4]
Output: 2
Explanation: After inserting 3, 6, 0, 9, deque holds [0, 3, 6, 9], and 5 cannot be inserted at either end while maintaining the increasing order. Hence, one deque is not enough. The elements can be arranged into two deques: [0, 3] and [4, 5, 6, 9]. Concatenating them forms a sorted array. Hence, the minimum number of deques required is 2.
``` ```
Input: arr[] = [50, 45, 55, 60, 65, 40, 70, 35, 30, 75]
Output: 1
Explanation: All elements can be inserted into a single deque to obtain [30, 35, 40, 45, 50, 55, 60, 65, 70, 75]. Hence, only one deque is required.
```

## Solution

**Language:** Java  
**Runtime:** 0.29 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T06:10:26.075Z  

```java
import java.util.Arrays;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[][] pairs = new int[n][2];

        for (int i = 0; i < n; i++) {
            pairs[i][0] = arr[i];
            pairs[i][1] = i;
        }

        // Value ke basis par sort karein
        Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));

        int deques = 1;
        // dir = -1 (decreasing index trend / front insertion), dir = 1 (increasing index trend / back insertion)
        int dir = -1; 

        for (int i = 1; i < n; i++) {
            if (dir == -1) {
                if (pairs[i][1] > pairs[i - 1][1]) {
                    dir = 1; // Ab back mein insert ho raha hai
                }
            } else {
                if (pairs[i][1] < pairs[i - 1][1]) {
                    deques++; // Naya deque start karna padega
                    dir = -1;
                }
            }
        }

        return deques;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-deques-to-sort-an-array/1)