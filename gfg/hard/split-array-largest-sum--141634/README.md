# Split Array Largest Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an array  **arr[]**  and an integer  **k**, divide the array into  **k**  contiguous subarrays such that the  **maximum** sum among these subarrays is  **minimized**. Find this minimum possible  **maximum sum**.

 **Examples:** 

```
Input: arr[] = [1, 2, 3, 4], k = 3
Output: 4
Explanation: Optimal Split is [1, 2], [3], [4]. Maximum sum of all subarrays is 4, which is minimum possible for 3 splits.

```

```
Input: arr[] = [1, 1, 2], k = 2
Output: 2
Explanation: Splitting the array as [1, 1] and [2] is optimal. This results in a maximum sum subarray of 2.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T14:16:45.620Z  

```java
class Solution {
    public int splitArray(int[] arr, int k) {
        int n = arr.length;
        if (k > n) return -1; // Agar parts array size se bade hain

        long low = 0, high = 0;
        for (int num : arr) {
            low = Math.max(low, num); // Min possible max sum (single largest element)
            high += num;              // Max possible max sum (sum of all elements)
        }

        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (isPossible(arr, k, mid)) {
                ans = mid;
                high = mid - 1; // Try to minimize further
            } else {
                low = mid + 1;  // Need bigger max sum
            }
        }

        return (int) ans;
    }

    private boolean isPossible(int[] arr, int k, long maxSum) {
        int parts = 1;
        long currentSum = 0;

        for (int num : arr) {
            currentSum += num;
            if (currentSum > maxSum) {
                parts++;
                currentSum = num;
                if (parts > k) return false;
            }
        }
        return true;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-array-largest-sum--141634/1)