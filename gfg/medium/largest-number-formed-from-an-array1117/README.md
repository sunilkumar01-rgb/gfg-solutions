# Largest by Concatenating Array Elements

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of integers  **arr[]**  representing non-negative integers, arrange them so that after concatenating all of them in order, it results in the largest possible number. Since the result may be very large, return it as a string.

 **Examples:** 

```
Input: arr[] = [3, 30, 34, 5, 9]
Output: 9534330
Explanation: Given numbers are [3, 30, 34, 5, 9], the arrangement [9, 5, 34, 3, 30] gives the largest value.
```

```
Input: arr[] = [54, 546, 548, 60]
Output: 6054854654
Explanation: Given numbers are [54, 546, 548, 60], the arrangement [60, 548, 546, 54] gives the largest value.

```

```
Input: arr[] = [3, 4, 6, 5, 9]
Output: 96543
Explanation: Given numbers are [3, 4, 6, 5, 9], the arrangement [9, 6, 5, 4, 3] gives the largest value.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:54:54.542Z  

```java
import java.util.Arrays;

class Solution {
    public String findLargest(int[] arr) {
        int n = arr.length;
        String[] strArr = new String[n];

        // 1. Convert all integers to Strings
        for (int i = 0; i < n; i++) {
            strArr[i] = String.valueOf(arr[i]);
        }

        // 2. Sort using a custom comparator: compare (b + a) vs (a + b)
        Arrays.sort(strArr, (a, b) -> (b + a).compareTo(a + b));

        // 3. Edge case: if the largest number is "0", the whole array is zeros
        if (strArr[0].equals("0")) {
            return "0";
        }

        // 4. Concatenate all sorted strings efficiently
        StringBuilder result = new StringBuilder();
        for (String s : strArr) {
            result.append(s);
        }

        return result.toString();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-number-formed-from-an-array1117/1)