# Minimum Swaps to Group Elements <=  K

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr**  and a number  **k**. One can apply a swap operation on the array any number of times, i.e choose any two index i and j (i < j) and swap arr[i], arr[j]. Find the  **minimum**  number of swaps required to bring all the numbers less than or equal to  **k**  together, i.e. make them a contiguous subarray.

 **Examples :** 

```
Input: arr[] = [2, 1, 5, 6, 3], k = 3
Output: 1
Explanation: To bring elements 2, 1, 3 together, swap index 2 with 4 (0-based indexing), i.e. element arr[2] = 5 with arr[4] = 3 such that final array will be- arr[] = [2, 1, 3, 6, 5]

```

```
Input: arr[] = [2, 7, 9, 5, 8, 7, 4], k = 6 
Output: 2 
Explanation: To bring elements 2, 5, 4 together, swap index 0 with 2 (0-based indexing) and index 4 with 6 (0-based indexing) such that final array will be- arr[] = [9, 7, 2, 5, 4, 7, 8]

```

```
Input: arr[] = [2, 4, 5, 3, 6, 1, 8], k = 6 
Output: 0
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:55:55.706Z  

```java
class Solution {
    int minSwap(int[] arr, int k) {
        int n = arr.length;

        // 1. Count total elements <= k (this is our fixed window size)
        int good = 0;
        for (int num : arr) {
            if (num <= k) {
                good++;
            }
        }

        // Edge case: 0 or all elements are <= k, so 0 swaps needed
        if (good <= 1 || good == n) {
            return 0;
        }

        // 2. Count elements > k ("bad" elements) in the first window of size 'good'
        int bad = 0;
        for (int i = 0; i < good; i++) {
            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // 3. Slide the window from index 1 to n - good
        for (int i = 0, j = good; j < n; i++, j++) {
            // Remove the outgoing element on the left
            if (arr[i] > k) {
                bad--;
            }
            // Add the incoming element on the right
            if (arr[j] > k) {
                bad++;
            }
            // Update the minimum swaps required
            minSwaps = Math.min(minSwaps, bad);
        }

        return minSwaps;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-swaps-required-to-bring-all-elements-less-than-or-equal-to-k-together4847/1)