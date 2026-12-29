# Additive Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An **additive number** is a string whose digits can form an **additive sequence**.

A valid **additive sequence** should contain **at least** three numbers. Except for the first two numbers, each subsequent number in the sequence must be the sum of the preceding two.

Given a string containing only digits, return `true` if it is an **additive number** or `false` otherwise.

 **Note:** Numbers in the additive sequence **cannot** have leading zeros, so sequence `1, 2, 03` or `1, 02, 3` is invalid.

 

 **Example 1:** 

```
Input: "112358"
Output: true
Explanation: 
The digits can form an additive sequence: 1, 1, 2, 3, 5, 8. 
1 + 1 = 2, 1 + 2 = 3, 2 + 3 = 5, 3 + 5 = 8

```

 **Example 2:** 

```
Input: "199100199"
Output: true
Explanation: 
The additive sequence is: 1, 99, 100, 199. 
1 + 99 = 100, 99 + 100 = 199

```

 

 **Constraints:** 

- `1 <= num.length <= 35`
- `num` consists only of digits.

 

 **Follow up:** How would you handle overflow for very large input integers?

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 91.34%)  
**Memory:** 42.4 MB (beats 57.14%)  
**Submitted:** 2026-12-29T12:02:17.776Z  

```java
class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        for (int i = 1; i <= n / 2; i++) {
            if (num.charAt(0) == '0' && i > 1) break;
            long num1 = Long.parseLong(num.substring(0, i));

            for (int j = 1; Math.max(i, j) <= n - i - j; j++) {
                if (num.charAt(i) == '0' && j > 1) break;
                long num2 = Long.parseLong(num.substring(i, i + j));

                if (isValid(num1, num2, i + j, num)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean isValid(long num1, long num2, int start, String num) {
        while (start < num.length()) {
            long sum = num1 + num2;
            String sumStr = String.valueOf(sum);
            if (!num.startsWith(sumStr, start)) {
                return false;
            }
            start += sumStr.length();
            num1 = num2;
            num2 = sum;
        }
        return true;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/additive-number/)