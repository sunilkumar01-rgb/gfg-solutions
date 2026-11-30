# Amount of Time for Binary Tree to Be Infected

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given the `root` of a binary tree with  **unique**  values, and an integer `start`. At minute `0`, an  **infection**  starts from the node with value `start`.

Each minute, a node becomes infected if:

- The node is currently uninfected.
- The node is adjacent to an infected node.

Return  *the number of minutes needed for the entire tree to be infected.* 

 

 **Example 1:** 

```
Input: root = [1,5,3,null,4,10,6,9,2], start = 3
Output: 4
Explanation: The following nodes are infected during:
- Minute 0: Node 3
- Minute 1: Nodes 1, 10 and 6
- Minute 2: Node 5
- Minute 3: Node 4
- Minute 4: Nodes 9 and 2
It takes 4 minutes for the whole tree to be infected so we return 4.

```

 **Example 2:** 

```
Input: root = [1], start = 1
Output: 0
Explanation: At minute 0, the only node in the tree is infected so we return 0.

```

 

 **Constraints:** 

- The number of nodes in the tree is in the range [1, 105].
- 1 <= Node.val <= 105
- Each node has a unique value.
- A node with a value of start exists in the tree.

## Solution

**Language:** Java  
**Runtime:** 121 ms (beats 22.07%)  
**Memory:** 180.8 MB (beats 5.02%)  
**Submitted:** 2026-11-30T17:40:57.461Z  

```java
import java.util.*;

class Solution {
    public int amountOfTime(TreeNode root, int start) {
        HashMap<Integer, List<Integer>> adj = new HashMap<>();
        buildGraph(root, null, adj);
        
        Queue<Integer> q = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        q.add(start);
        visited.add(start);
        int time = 0;
        
        while (!q.isEmpty()) {
            int size = q.size();
            boolean infected = false;
            for (int i = 0; i < size; i++) {
                int curr = q.poll();
                for (int neighbor : adj.getOrDefault(curr, new ArrayList<>())) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        q.add(neighbor);
                        infected = true;
                    }
                }
            }
            if (infected) time++;
        }
        return time;
    }
    
    private void buildGraph(TreeNode node, TreeNode parent, HashMap<Integer, List<Integer>> adj) {
        if (node == null) return;
        
        if (parent != null) {
            adj.putIfAbsent(node.val, new ArrayList<>());
            adj.putIfAbsent(parent.val, new ArrayList<>());
            adj.get(node.val).add(parent.val);
            adj.get(parent.val).add(node.val);
        }
        
        buildGraph(node.left, node, adj);
        buildGraph(node.right, node, adj);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/amount-of-time-for-binary-tree-to-be-infected/)