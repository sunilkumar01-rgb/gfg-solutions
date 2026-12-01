# Step-By-Step Directions From a Binary Tree Node to Another

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the `root` of a  **binary tree**  with `n` nodes. Each node is uniquely assigned a value from `1` to `n`. You are also given an integer `startValue` representing the value of the start node `s`, and a different integer `destValue` representing the value of the destination node `t`.

Find the  **shortest path**  starting from node `s` and ending at node `t`. Generate step-by-step directions of such path as a string consisting of only the  **uppercase**  letters `'L'`, `'R'`, and `'U'`. Each letter indicates a specific direction:

- 'L' means to go from a node to its left child node.
- 'R' means to go from a node to its right child node.
- 'U' means to go from a node to its parent node.

Return  *the step-by-step directions of the  **shortest path**  from node* `s` *to node*  `t`.

 

 **Example 1:** 

```
Input: root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
Output: "UURL"
Explanation: The shortest path is: 3 → 1 → 5 → 2 → 6.

```

 **Example 2:** 

```
Input: root = [2,1], startValue = 2, destValue = 1
Output: "L"
Explanation: The shortest path is: 2 → 1.

```

 

 **Constraints:** 

- The number of nodes in the tree is n.
- 2 <= n <= 105
- 1 <= Node.val <= n
- All the values in the tree are unique.
- 1 <= startValue, destValue <= n
- startValue != destValue

## Solution

**Language:** Java  
**Runtime:** 34 ms (beats 50.74%)  
**Memory:** 93.2 MB (beats 62.87%)  
**Submitted:** 2026-12-01T17:26:28.240Z  

```java
class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder startPath = new StringBuilder();
        StringBuilder destPath = new StringBuilder();
        
        findPath(root, startValue, startPath);
        findPath(root, destValue, destPath);
        
        // Remove common prefix (LCA tak ka path)
        int i = 0, j = 0;
        while (i < startPath.length() && j < destPath.length() && startPath.charAt(i) == destPath.charAt(j)) {
            i++; j++;
        }
        
        StringBuilder ans = new StringBuilder();
        for (int k = i; k < startPath.length(); k++) {
            ans.append('U');
        }
        ans.append(destPath.substring(j));
        
        return ans.toString();
    }
    
    private boolean findPath(TreeNode root, int target, StringBuilder path) {
        if (root == null) return false;
        if (root.val == target) return true;
        
        path.append('L');
        if (findPath(root.left, target, path)) return true;
        path.deleteCharAt(path.length() - 1);
        
        path.append('R');
        if (findPath(root.right, target, path)) return true;
        path.deleteCharAt(path.length() - 1);
        
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/step-by-step-directions-from-a-binary-tree-node-to-another/)