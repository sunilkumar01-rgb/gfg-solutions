# Expression Add Operators

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a string `num` that contains only digits and an integer `target`, return  ***all possibilities**  to insert the binary operators  *`'+'`*,  *`'-'`*, and/or  *`'* '` *between the digits of* `num` *so that the resultant expression evaluates to the* `target` *value*.

Note that operands in the returned expressions  **should not**  contain leading zeros.

 **Note**  that a number can contain multiple digits.

 

Original
Java
 **Example 1:** 

```
Input: num = "123", target = 6
Output: ["1 *2* 3","1+2+3"]
Explanation: Both "1 *2* 3" and "1+2+3" evaluate to 6.

```

 **Example 2:** 

```
Input: num = "232", target = 8
Output: ["2 *3+2","2+3* 2"]
Explanation: Both "2 *3+2" and "2+3* 2" evaluate to 8.

```

 **Example 3:** 

```
Input: num = "3456237490", target = 9191
Output: []
Explanation: There are no expressions that can be created from "3456237490" to evaluate to 9191.

```

 

 **Constraints:** 

- 1 <= num.length <= 10
- num consists of only digits.
- -231 <= target <= 231 - 1

## Solution

**Language:** Java  
**Runtime:** 133 ms (beats 38.02%)  
**Memory:** 52.4 MB (beats 49.00%)  
**Submitted:** 2026-12-05T10:03:08.673Z  

```java
import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        if (num == null || num.length() == 0) return ans;
        backtrack(num, target, 0, 0, 0, "", ans);
        return ans;
    }
    
    private void backtrack(String num, int target, int index, long currentVal, long prevVal, String path, List<String> ans) {
        if (index == num.length()) {
            if (currentVal == target) {
                ans.add(path);
            }
            return;
        }
        
        for (int i = index; i < num.length(); i++) {
            // Leading zeros allowed nahi hain (except "0" itself)
            if (i != index && num.charAt(index) == '0') break;
            
            long val = Long.parseLong(num.substring(index, i + 1));
            
            if (index == 0) {
                // Pehla number, koi operator nahi
                backtrack(num, target, i + 1, val, val, path + val, ans);
            } else {
                // Addition
                backtrack(num, target, i + 1, currentVal + val, val, path + "+" + val, ans);
                // Subtraction
                backtrack(num, target, i + 1, currentVal - val, -val, path + "-" + val, ans);
                // Multiplication (Backtrack logic: (currentVal - prevVal) + (prevVal * val))
                backtrack(num, target, i + 1, currentVal - prevVal + prevVal * val, prevVal * val, path + "*" + val, ans);
            }
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/expression-add-operators/)