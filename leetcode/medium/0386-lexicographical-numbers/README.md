# Lexicographical Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer `n`, return all the numbers in the range `[1, n]` sorted in lexicographical order.

You must write an algorithm that runs in `O(n)` time and uses `O(1)` extra space. 

 

Original
Java
 **Example 1:** 

```
Input: n = 13
Output: [1,10,11,12,13,2,3,4,5,6,7,8,9]

```

 **Example 2:** 

```
Input: n = 2
Output: [1,2]

```

 

 **Constraints:** 

- 1 <= n <= 5 * 104

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 32.12%)  
**Memory:** 49.3 MB (beats 85.22%)  
**Submitted:** 2026-12-07T13:21:43.765Z  

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> ans = new ArrayList<>();
        int curr = 1;
        
        for (int i = 1; i <= n; i++) {
            ans.add(curr);
            
            // Agar curr * 10 <= n hai, toh next number usi ka child hoga
            if (curr * 10 <= n) {
                curr *= 10;
            } else {
                // Warna next sibling par jao
                if (curr >= n) {
                    curr /= 10;
                }
                curr++;
                // Trailing zeros ko remove karo (jaise 19 ke baad 2 aana chahiye, 20 nahi)
                while (curr % 10 == 0) {
                    curr /= 10;
                }
            }
        }
        
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/lexicographical-numbers/)