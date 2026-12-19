# Alternates in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an array **arr[]**, the task is to return a list elements of arr in alternate order (starting from index 0).

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4]
Output: 1 3
Explanation:
Take first element: 1
Skip second element: 2
Take third element: 3
Skip fourth element: 4
``` ```
Input: arr[] = [1, 2, 3, 4, 5]
Output: 1 3 5
Explanation:
Take first element: 1
Skip second element: 2
Take third element: 3
Skip fourth element: 4
Take fifth element: 5
```

## Solution

**Language:** Java  
**Runtime:** 0.99 s  
**Memory:** N/A  
**Submitted:** 2026-12-19T17:02:53.258Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getAlternates(int arr[]) {
        ArrayList<Integer> result = new ArrayList<>();

        // Start at index 0 and step by 2 to pick alternate elements
        for (int i = 0; i < arr.length; i += 2) {
            result.add(arr[i]);
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-alternate-elements-of-an-array/1)