# Kth Ancestor in a Tree

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a  **binary tree** with  **n**  nodes, a target  **node**  value, and a positive integer  **k**, find the  **kth ancestor**  of the given node.

The kth ancestor of a node is the node that lies k levels above it in the tree. If the given node does not have a kth ancestor, return  **-1**.

 **Notes** 

- It is guaranteed that the given node exists in the binary tree.
- All node values in the tree are distinct.

 **Examples :** 

```
Input: root = [1, 2, 3, 4, 5], k = 2, node = 4

Output: 1
Explanation: The ancestors of node 4 are 2 and 1. Moving 2 levels upward from node 4 reaches node 1, so the output is 1.
```

```
Input: root = [1, 2, 3], k = 1, node = 3    

Output: 1
Explanation: The parent (1st ancestor) of node 3 is 1. Therefore, the output is 1.

```

```
Input: root = [1, 3, 2], k = 3, node = 2  

Output: -1
Explanation: Node 2 has only one ancestor, which is 1. Since a 3rd ancestor does not exist, the output is -1.
```

 **Constraints:** 
1 ≤ n ≤ 105
1 ≤ k ≤ 100
1 ≤ Node->data ≤ n

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-10T10:27:09.154Z  

```java
class Solution {
    static int kthAncestor(Node root, int k, int node) {
        // Path find karo root se target node tak
        java.util.ArrayList<Integer> path = new java.util.ArrayList<>();
        if (!findPath(root, node, path)) {
            return -1;
        }

        // Path ka size check karo (kitne ancestors hain)
        // Agar path size <= k hai, matlab k-th ancestor exist nahi karta
        if (path.size() <= k) {
            return -1;
        }

        // k-th ancestor path ke (size - 1 - k) index par hoga
        return path.get(path.size() - 1 - k);
    }

    private static boolean findPath(Node root, int target, java.util.ArrayList<Integer> path) {
        if (root == null) return false;

        path.add(root.data); // Current node ko path me daalo

        if (root.data == target) return true;

        // Left ya Right me target dhundho
        if (findPath(root.left, target, path) || findPath(root.right, target, path)) {
            return true;
        }

        // Agar target nahi mila, toh path se hatao (backtrack)
        path.remove(path.size() - 1);
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/kth-ancestor-in-a-tree/1)