# Generating All Subarrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[]**, generate and return all possible subarrays. The subarrays must be returned in the following order:       1. Subarrays starting from the first element, followed by subarrays starting from the second element, and so on.       2. For each starting index, subarrays should be in increasing length.

 **Examples** : 

```
Input: arr[] = [1, 2, 3]
Output: [[1], [1, 2], [1, 2, 3], [2], [2, 3], [3]]
Explanation: Starting with the first element, we generate subarrays [1], [1, 2], and [1, 2, 3]. Then, starting from the second element, we get [2] and [2, 3].  Finally, starting from the third element, we only get [3].
``` ```
Input: arr[] = [1, 2]
Output: [[1], [1, 2], [2]]
Explanation: Starting with the first element, we generate subarrays [1] and [1, 2]. Then, starting from the second element, we get [2].
``` ```
Input: arr[] = [1, 1]
Output: [[1], [1, 1], [1]]
Explanation: Starting with the first element, we generate subarrays [1] and [1, 1] (including both elements). Starting from the second element, we only get the subarray [1].
```

## Solution

**Language:** Java  
**Runtime:** 4.43 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T17:19:39.717Z  

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> getSubArrays(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        int n = arr.length;

        // Outer loop: starting index 'i'
        for (int i = 0; i < n; i++) {
            List<Integer> currentSubarray = new ArrayList<>();

            // Inner loop: ending index 'j'
            for (int j = i; j < n; j++) {
                currentSubarray.add(arr[j]);

                // Current subarray ki copy result mein add karein
                result.add(new ArrayList<>(currentSubarray));
            }
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/generating-all-subarrays/1)