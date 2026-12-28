# Basic Calculator II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string `s` which represents an expression, *evaluate this expression and return its value*. 

The integer division should truncate toward zero.

You may assume that the given expression is always valid. All intermediate results will be in the range of `[-231, 231 - 1]`.

 **Note:** You are not allowed to use any built-in function which evaluates strings as mathematical expressions, such as `eval()`.

 

Original
Java
 **Example 1:** 

```
Input: s = "3+2*2"
Output: 7

```

 **Example 2:** 

```
Input: s = " 3/2 "
Output: 1

```

 **Example 3:** 

```
Input: s = " 3+5 / 2 "
Output: 5

```

 

 **Constraints:** 

- `1 <= s.length <= 3 * 105`
- `s` consists of integers and operators `('+', '-', '*', '/')` separated by some number of spaces.
- `s` represents a valid expression.
- All the integers in the expression are non-negative integers in the range `[0, 231 - 1]`.
- The answer is **guaranteed** to fit in a **32-bit integer**.

## Solution

**Language:** Java  
**Runtime:** 16 ms (beats 78.56%)  
**Memory:** 46 MB (beats 88.18%)  
**Submitted:** 2026-12-28T11:55:21.134Z  

```java
class Solution {
    public int calculate(String s) {
        int result = 0;
        int lastNumber = 0;
        int currentNumber = 0;
        char operation = '+';
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                currentNumber = currentNumber * 10 + (c - '0');
            }
            if ((!Character.isDigit(c) && !Character.isWhitespace(c)) || i == s.length() - 1) {
                if (operation == '+') {
                    result += lastNumber;
                    lastNumber = currentNumber;
                } else if (operation == '-') {
                    result += lastNumber;
                    lastNumber = -currentNumber;
                } else if (operation == '*') {
                    lastNumber = lastNumber * currentNumber;
                } else if (operation == '/') {
                    lastNumber = lastNumber / currentNumber;
                }
                operation = c;
                currentNumber = 0;
            }
        }
        
        result += lastNumber;
        return result;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/basic-calculator-ii/)