# Smallest String With Swaps

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s`, and an array of pairs of indices in the string `pairs` where `pairs[i] = [a, b]` indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given `pairs`  **any number of times**.

Return the lexicographically smallest string that `s` can be changed to after using the swaps.

 

Original
Java
 **Example 1:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"

```

 **Example 2:** 

```
Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
```

 **Example 3:** 

```
Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"

```

 

 **Constraints:** 

- 1 <= s.length <= 10^5
- 0 <= pairs.length <= 10^5
- 0 <= pairs[i][0], pairs[i][1] < s.length
- s only contains lower case English letters.

## Solution

**Language:** Java  
**Runtime:** 40 ms (beats 81.62%)  
**Memory:** 85.4 MB (beats 75.30%)  
**Submitted:** 2026-12-02T17:30:36.909Z  

```java
import java.util.*;

class Solution {
    int[] parent;
    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        
        // Pairs ko union karo
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        
        // Har component ke liye characters collect karo
        HashMap<Integer, List<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }
        
        // Har component ke characters ko sort karo
        for (List<Character> list : map.values()) {
            Collections.sort(list);
        }
        
        // Reconstruct string
        char[] ans = new char[n];
        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            int idx = indexMap.getOrDefault(root, 0);
            ans[i] = map.get(root).get(idx);
            indexMap.put(root, idx + 1);
        }
        
        return new String(ans);
    }
    
    private int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
    
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/smallest-string-with-swaps/)