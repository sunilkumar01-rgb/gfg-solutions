# Sorted Subsequence of Size 3

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array **arr[]**, find any subsequence of three elements such that, arr[i] < arr[j] < arr[k] and (i < j < k).

Return the three elements as an array, in the order they appear in arr[]. If no such subsequence exists, return an empty array.

 **Note:** Multiple valid subsequences may exist, and you may return any one of them.

 **Examples :** 

```
Input: arr[] = [12, 11, 10, 5, 6, 2, 30]
Output: [5, 6, 30]
Explanation: As 5 < 6 < 30, and they appear in the same sequence in the array.
``` ```
Input: arr[] = [1, 2, 3, 4]
Output: [1, 2, 3]
Explanation: 1 < 2 < 3, and they appear in this order in the array. Other valid answers are [1, 2, 4], [1, 3, 4] and [2, 3, 4].
``` ```
Input: arr[] = [4, 3, 2, 1]
Output: []
Explanation: The array is in decreasing order, so no such subsequence exists.
```

## Solution

**Language:** Java  
**Runtime:** 0.52 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T11:49:40.227Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> find3Numbers(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int prevFirst = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
                prevFirst = first;
            } else {
                ans.add(prevFirst);
                ans.add(second);
                ans.add(num);
                return ans;
            }
        }
        return ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sorted-subsequence-of-size-3/1)