# Optimal binary search tree

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a set of distinct keys in sorted order, which is represent by **keys[]**. Each key ki represents a data record that is accessed during a search operation. For all the keys, you are also given a frequency array **freq[],** which denotes how many times key ki is searched for. The **cost** of accessing a key in a binary search tree is calculated by **multiplying** its access frequency by the level at which it appears in the tree. Therefore different arrangements of keys in the BST gives different total search costs.

Your task is to calculate the **minimum** total search cost required to construct a binary search tree containing all the keys.

 **Note:** Consider the root of the BST is at level 1.

 **Examples:** 

```
Input: keys[] = [10, 12], freq[] = [34, 50]
Output: 118
Explaination: There can be following two possible BSTs
                                
The cost of tree I is 34 *1 + 50* 2 = 134
The cost of tree II is 50 *1 + 34* 2 = 118
``` ```
Input: keys[] = [10, 12, 20], freq[] = [34, 8, 50]
Output: 142
Explaination: There can be many possible BSTs
 
Among all possible BSTs, 
cost of the 5th BST is minimum.  
Cost of this BST is 1 *50 + 2* 34 + 3*8 = 142
```

 **Constraints:** 1 ≤ keys.size() = freq.size() ≤ 100 1 ≤ keys[i], freq[i] ≤ 104

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T17:23:25.246Z  

```java
class Solution {
    public int minCost(int keys[], int freq[]) {
        int n = keys.length;

        // 1. Precompute prefix sums of frequencies for O(1) range sum queries
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + freq[i];
        }

        // dp[i][j] = minimum search cost for keys from index i to j
        int[][] dp = new int[n][n];

        // 2. Base case: subarrays of length 1 have cost equal to their own frequency (level 1)
        for (int i = 0; i < n; i++) {
            dp[i][i] = freq[i];
        }

        // 3. Build solutions for subarray lengths from 2 up to n
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                // Total frequency of all keys in range [i ... j]
                int freqSum = prefix[j + 1] - prefix[i];

                // Try every key 'r' in [i ... j] as the root
                for (int r = i; r <= j; r++) {
                    int leftCost = (r > i) ? dp[i][r - 1] : 0;
                    int rightCost = (r < j) ? dp[r + 1][j] : 0;

                    int totalCost = leftCost + rightCost + freqSum;
                    dp[i][j] = Math.min(dp[i][j], totalCost);
                }
            }
        }

        return dp[0][n - 1];
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/optimal-binary-search-tree2214/1)