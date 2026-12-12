# Partition Equal Subset Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr[],** determine if it can be partitioned into two subsets such that the sum of elements in both parts is the  **same.** 

 **Note:**  Each element must be in exactly one subset.

 **Examples:** 

```
Input: arr = [1, 5, 11, 5]
Output: true
Explanation: The two parts are [1, 5, 5] and [11].

```

```
Input: arr = [1, 3, 5]
Output: false
Explanation: This array can never be partitioned into two such parts.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:05:38.835Z  

```java
class Solution {
    static boolean equalPartition(int arr[]) {
        int n = arr.length;
        int sum = 0;

        // Total sum calculate karo
        for (int num : arr) {
            sum += num;
        }

        // Agar total sum odd hai, toh equal partition possible nahi hai
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        // dp[i] matlab: kya sum 'i' banana possible hai?
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; // Sum 0 hamesha possible hai (kuch na lo)

        for (int num : arr) {
            // Peeche se aage update karo (0-1 Knapsack logic)
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/subset-sum-problem2014/1)