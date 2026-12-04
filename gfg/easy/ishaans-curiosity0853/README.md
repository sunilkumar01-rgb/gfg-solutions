# Bitwise OR of Range

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integers  **l**  and  **r**, find the  **bitwise OR**  of all the integers in the inclusive range  **[l, r]**. Return the resulting bitwise OR value.

 **Examples:** 

```
Input: l = 3, r = 8
Output: 15
Explanation: The bitwise or for (3|4|5|6|7|8) = 15.
```

```
Input: l = 12, r = 18
Output: 31
Explanation: The bitwise or for (12|13|14|15|16|17|18) = 31.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T17:50:26.527Z  

```java
class Solution {
    public int rangeBitwiseOr(int l, int r) {
        int result = l;
        // Har number ka OR lete jao jab tak r se bada na ho jaye
        // (Par ye O(r-l) ho sakta hai, isliye bitwise trick use karte hain)

        int shift = 0;
        // Trick: Jab tak dono barabar nahi hote, unhe right shift karo
        // OR me pichle bit ka koi effect nahi hota, agar dono me diff bit hai toh OR 1 dega
        while (l < r) {
            l >>= 1;
            r >>= 1;
            shift++;
        }
        // Left shift karke wapas original position par laao, aur un bits ko 1 bana do
        return (l << shift) | ((1 << shift) - 1);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/ishaans-curiosity0853/1)