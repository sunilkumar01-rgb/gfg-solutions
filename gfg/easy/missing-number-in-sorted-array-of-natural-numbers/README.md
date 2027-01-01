# Missing Number in Sorted Array of Natural Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a sorted array **arr[]** of n-1 distinct integers containing elements in the range [ **1, n** ]. Exactly one integer from this range is missing in the array. Find the missing integer.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4, 6, 7, 8]
Output: 5
Explanation: The missing integer in the array is 5.
``` ```
Input: arr[] = [1, 2, 3, 4, 5, 6, 8, 9]
Output: 7
Explanation: The missing integer in the array is 7.
```

## Solution

**Language:** Java  
**Runtime:** 0.26 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T12:01:32.072Z  

```java
class Solution {
    int missingNumber(int arr[]) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] == mid + 1) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return low + 1;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/missing-number-in-sorted-array-of-natural-numbers/1)