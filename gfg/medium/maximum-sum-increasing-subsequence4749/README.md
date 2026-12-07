# Max Sum Increasing Subsequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of positive integers  **arr[]**, find the maximum sum of a subsequence such that the elements of the subsequence form a strictly increasing sequence. In other words, among all strictly increasing subsequences of the array, return the one with the largest possible sum.

 **Examples:** 

```
Input: arr[] = [1, 101, 2, 3, 100]
Output: 106
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 3, 100].
```

```
Input: arr[] = [4, 1, 2, 3]
Output: 6
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 3].

```

```
Input: arr[] = [4, 1, 2, 4]
Output: 7
Explanation: The maximum sum of an increasing sequence is obtained from [1, 2, 4].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T13:31:35.226Z  

```java
class Solution {
    public int maxSumIS(int arr[]) {
        int n = arr.length;
        if (n == 0) return 0;

        // dp[i] = maximum sum of increasing subsequence ending at index i
        int[] dp = new int[n];
        int maxSum = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = arr[i]; // Khud ka sum

            // Pichle saare elements check karo
            for (int j = 0; j < i; j++) {
                // Agar current element pichle se bada hai (strictly increasing)
                if (arr[i] > arr[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + arr[i]);
                }
            }
            // Overall maximum sum track karo
            maxSum = Math.max(maxSum, dp[i]);
        }

        return maxSum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximum-sum-increasing-subsequence4749/1)