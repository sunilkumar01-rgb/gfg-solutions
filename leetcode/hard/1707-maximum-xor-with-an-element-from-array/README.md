# Maximum XOR With an Element From Array

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given an array `nums` consisting of non-negative integers. You are also given a `queries` array, where `queries[i] = [xi, mi]`.

The answer to the `ith` query is the maximum bitwise `XOR` value of `xi` and any element of `nums` that does not exceed `mi`. In other words, the answer is `max(nums[j] XOR xi)` for all `j` such that `nums[j] <= mi`. If all elements in `nums` are larger than `mi`, then the answer is `-1`.

Return  *an integer array* `answer` *where* `answer.length == queries.length` *and* `answer[i]` *is the answer to the* `ith` *query.* 

 

Original
Java
 **Example 1:** 

```
Input: nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
Output: [3,3,7]
Explanation:
1) 0 and 1 are the only two integers not greater than 1. 0 XOR 3 = 3 and 1 XOR 3 = 2. The larger of the two is 3.
2) 1 XOR 2 = 3.
3) 5 XOR 2 = 7.

```

 **Example 2:** 

```
Input: nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
Output: [15,-1,5]

```

 

 **Constraints:** 

- 1 <= nums.length, queries.length <= 105
- queries[i].length == 2
- 0 <= nums[j], xi, mi <= 109

## Solution

**Language:** Java  
**Runtime:** 187 ms (beats 45.42%)  
**Memory:** 255.4 MB (beats 12.98%)  
**Submitted:** 2026-12-03T16:11:36.951Z  

```java
import java.util.Arrays;
import java.util.HashMap;

class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[2];
        int val;
    }
    
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int n = queries.length;
        int[] ans = new int[n];
        
        // Queries ko mi ke hisaab se sort karo (index ke saath)
        int[][] q = new int[n][3];
        for (int i = 0; i < n; i++) {
            q[i][0] = queries[i][0]; // xi
            q[i][1] = queries[i][1]; // mi
            q[i][2] = i; // original index
        }
        Arrays.sort(q, (a, b) -> a[1] - b[1]);
        
        TrieNode root = new TrieNode();
        int j = 0;
        
        for (int i = 0; i < n; i++) {
            int xi = q[i][0], mi = q[i][1], idx = q[i][2];
            
            // Jo numbers mi se chhote hain unhe Trie me insert karo
            while (j < nums.length && nums[j] <= mi) {
                insert(root, nums[j]);
                j++;
            }
            
            if (j == 0) ans[idx] = -1; // Koi number mila hi nahi
            else ans[idx] = getMaxXor(root, xi);
        }
        
        return ans;
    }
    
    private void insert(TrieNode root, int num) {
        TrieNode curr = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (curr.children[bit] == null) curr.children[bit] = new TrieNode();
            curr = curr.children[bit];
        }
        curr.val = num;
    }
    
    private int getMaxXor(TrieNode root, int num) {
        TrieNode curr = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (curr.children[1 - bit] != null) curr = curr.children[1 - bit];
            else curr = curr.children[bit];
        }
        return num ^ curr.val;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-xor-with-an-element-from-array/)