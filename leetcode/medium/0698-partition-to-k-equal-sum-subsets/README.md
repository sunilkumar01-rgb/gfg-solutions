# Partition to K Equal Sum Subsets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` and an integer `k`, return `true` if it is possible to divide this array into `k` non-empty subsets whose sums are all equal.

 

Original
Java
 **Example 1:** 

```
Input: nums = [4,3,2,3,5,2,1], k = 4
Output: true
Explanation: It is possible to divide it into 4 subsets (5), (1, 4), (2,3), (2,3) with equal sums.

```

 **Example 2:** 

```
Input: nums = [1,2,3,4], k = 3
Output: false

```

 

 **Constraints:** 

- 1 <= k <= nums.length <= 16
- 1 <= nums[i] <= 104
- The frequency of each element is in the range [1, 4].

## Solution

**Language:** Java  
**Runtime:** 1283 ms (beats 18.27%)  
**Memory:** 42.9 MB (beats 37.20%)  
**Submitted:** 2026-12-08T17:45:11.972Z  

```java
import java.util.Arrays;

class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int sum = 0;
        for (int num : nums) sum += num;
        if (sum % k != 0) return false;
        
        int target = sum / k;
        Arrays.sort(nums);
        
        // Bade numbers pehle rakho (optimization)
        int i = 0, j = nums.length - 1;
        while (i < j) {
            int temp = nums[i]; nums[i] = nums[j]; nums[j] = temp;
            i++; j--;
        }
        
        return backtrack(nums, new boolean[nums.length], 0, 0, k, target);
    }
    
    private boolean backtrack(int[] nums, boolean[] used, int start, int currentSum, int k, int target) {
        if (k == 1) return true; // Aakhri subset apne aap ban jayega
        
        if (currentSum == target) {
            return backtrack(nums, used, 0, 0, k - 1, target);
        }
        
        for (int i = start; i < nums.length; i++) {
            if (!used[i] && currentSum + nums[i] <= target) {
                used[i] = true;
                if (backtrack(nums, used, i + 1, currentSum + nums[i], k, target)) {
                    return true;
                }
                used[i] = false;
            }
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/)