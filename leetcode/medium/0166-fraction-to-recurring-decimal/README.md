# Fraction to Recurring Decimal

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given two integers representing the `numerator` and `denominator` of a fraction, return *the fraction in string format*.

If the fractional part is repeating, enclose the repeating part in parentheses

If multiple answers are possible, return **any of them**.

It is **guaranteed** that the length of the answer string is less than `104` for all the given inputs.

 **Note** that if the fraction can be represented as a *finite length string*, you **must** return it.

 

Original
Java
 **Example 1:** 

```
Input: numerator = 1, denominator = 2
Output: "0.5"

```

 **Example 2:** 

```
Input: numerator = 2, denominator = 1
Output: "2"

```

 **Example 3:** 

```
Input: numerator = 4, denominator = 333
Output: "0.(012)"

```

 

 **Constraints:** 

- `-231 <= numerator, denominator <= 231 - 1`
- `denominator != 0`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 83.11%)  
**Memory:** 41.9 MB (beats 86.42%)  
**Submitted:** 2026-12-27T10:11:04.881Z  

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public String fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) return "0";

        StringBuilder sb = new StringBuilder();
        // Sign check (XOR se check karein ki sirf ek negative hai kya)
        if ((numerator < 0) ^ (denominator < 0)) {
            sb.append("-");
        }

        long num = Math.abs((long) numerator);
        long den = Math.abs((long) denominator);

        // Integer part
        sb.append(num / den);
        long rem = num % den;
        if (rem == 0) {
            return sb.toString();
        }

        // Fractional part
        sb.append(".");
        Map<Long, Integer> map = new HashMap<>();

        while (rem != 0) {
            if (map.containsKey(rem)) {
                sb.insert(map.get(rem), "(");
                sb.append(")");
                break;
            }
            map.put(rem, sb.length());
            rem *= 10;
            sb.append(rem / den);
            rem %= den;
        }

        return sb.toString();
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/fraction-to-recurring-decimal/)