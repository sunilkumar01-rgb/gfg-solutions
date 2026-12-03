# Path Sum II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given the `root` of a binary tree and an integer `targetSum`, return  *all  **root-to-leaf**  paths where the sum of the node values in the path equals* `targetSum` *. Each path should be returned as a list of the node  **values**, not node references*.

A  **root-to-leaf**  path is a path starting from the root and ending at any leaf node. A  **leaf**  is a node with no children.

 

 **Example 1:** 

```
Input: root = [5,4,8,11,null,13,4,7,2,null,null,5,1], targetSum = 22
Output: [[5,4,11,2],[5,8,4,5]]
Explanation: There are two paths whose sum equals targetSum:
5 + 4 + 11 + 2 = 22
5 + 8 + 4 + 5 = 22

```

 **Example 2:** 

```
Input: root = [1,2,3], targetSum = 5
Output: []

```

 **Example 3:** 

```
Input: root = [1,2], targetSum = 0
Output: []

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range [0, 5000].
- -1000 <= Node.val <= 1000
- -1000 <= targetSum <= 1000

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 44.8 MB (beats 76.08%)  
**Submitted:** 2026-12-03T16:12:52.844Z  

```java
import java.util.*;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(root, targetSum, new ArrayList<>(), ans);
        return ans;
    }
    
    private void backtrack(TreeNode node, int sum, List<Integer> curr, List<List<Integer>> ans) {
        if (node == null) return;
        curr.add(node.val);
        
        if (node.left == null && node.right == null && sum == node.val) {
            ans.add(new ArrayList<>(curr));
        } else {
            backtrack(node.left, sum - node.val, curr, ans);
            backtrack(node.right, sum - node.val, curr, ans);
        }
        curr.remove(curr.size() - 1);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/path-sum-ii/)