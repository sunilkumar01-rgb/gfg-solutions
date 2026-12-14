# Next Permutation

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A  **permutation**  of an array of integers is an arrangement of its members into a sequence or linear order.

- For example, for arr = [1, 2, 3], the following are all the permutations of arr: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1].

The  **next permutation**  of an array of integers is the next lexicographically greater permutation of its integer. More formally, if all the permutations of the array are sorted in one container according to their lexicographical order, then the  **next permutation**  of that array is the permutation that follows it in the sorted container. If such arrangement is not possible, the array must be rearranged as the lowest possible order (i.e., sorted in ascending order).

Examples:

- The next permutation of arr = [1, 2, 3] is [1, 3, 2].
- The next permutation of arr = [2, 3, 1] is [3, 1, 2].
- The next permutation of arr = [3, 2, 1] is [1, 2, 3] because [3, 2, 1] does not have a lexicographical larger rearrangement.

Given an array of integers `nums`,  *find the next permutation of*  `nums`.

The replacement must be  **in place**  and use only constant extra memory.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [1,3,2]

```

 **Example 2:** 

```
Input: nums = [3,2,1]
Output: [1,2,3]

```

 **Example 3:** 

```
Input: nums = [1,1,5]
Output: [1,5,1]

```

 

 **Constraints:** 

- 1 <= nums.length <= 100
- 0 <= nums[i] <= 100

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 68.79%)  
**Memory:** 44.3 MB (beats 27.68%)  
**Submitted:** 2026-12-14T15:59:52.466Z  

```java
class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = n - 2;

        // 1. Find the first index 'i' from the right where nums[i] < nums[i + 1]
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        // 2. If such a pivot exists, find the smallest number larger than nums[i] on its right
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }

        // 3. Reverse the suffix from (i + 1) to the end to make it as small as possible
        reverse(nums, i + 1, n - 1);
    }

    private void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/next-permutation/)