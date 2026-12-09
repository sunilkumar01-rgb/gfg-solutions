# Number of Pairs Satisfying Inequality

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given two  **0-indexed**  integer arrays `nums1` and `nums2`, each of size `n`, and an integer `diff`. Find the number of  **pairs**  `(i, j)` such that:

- 0 <= i < j <= n - 1 and
- nums1[i] - nums1[j] <= nums2[i] - nums2[j] + diff.

Return *the  **number of pairs**  that satisfy the conditions.* 

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [3,2,5], nums2 = [2,2,1], diff = 1
Output: 3
Explanation:
There are 3 pairs that satisfy the conditions:
1. i = 0, j = 1: 3 - 2 <= 2 - 2 + 1. Since i < j and 1 <= 1, this pair satisfies the conditions.
2. i = 0, j = 2: 3 - 5 <= 2 - 1 + 1. Since i < j and -2 <= 2, this pair satisfies the conditions.
3. i = 1, j = 2: 2 - 5 <= 2 - 1 + 1. Since i < j and -3 <= 2, this pair satisfies the conditions.
Therefore, we return 3.

```

 **Example 2:** 

```
Input: nums1 = [3,-1], nums2 = [-2,2], diff = -1
Output: 0
Explanation:
Since there does not exist any pair that satisfies the conditions, we return 0.

```

 

 **Constraints:** 

- n == nums1.length == nums2.length
- 2 <= n <= 105
- -104 <= nums1[i], nums2[i] <= 104
- -104 <= diff <= 104

## Solution

**Language:** Java  
**Runtime:** 47 ms (beats 51.85%)  
**Memory:** 81.2 MB (beats 53.09%)  
**Submitted:** 2026-12-09T14:17:20.407Z  

```java
class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int diff) {
        int n = nums1.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nums1[i] - nums2[i];
        }
        return mergeSort(arr, 0, n - 1, diff);
    }
    
    private long mergeSort(int[] arr, int left, int right, int diff) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = mergeSort(arr, left, mid, diff) + mergeSort(arr, mid + 1, right, diff);
        
        int j = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (j <= right && arr[i] > arr[j] + diff) {
                j++;
            }
            count += (right - j + 1);
        }
        
        java.util.Arrays.sort(arr, left, right + 1);
        return count;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/number-of-pairs-satisfying-inequality/)