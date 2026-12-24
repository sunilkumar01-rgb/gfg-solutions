# Count and Say

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

The **count-and-say** sequence is a sequence of digit strings defined by the recursive formula:

- `countAndSay(1) = "1"`
- `countAndSay(n)` is the run-length encoding of `countAndSay(n - 1)`.

Run-length encoding (RLE) is a string compression method that works by replacing each maximal group of consecutive identical characters with the concatenation of the length of the group followed by the character itself. For example, to compress the string `"3322251"` we replace `"33"` with `"23"`, replace `"222"` with `"32"`, replace `"5"` with `"15"`, and replace `"1"` with `"11"`. Thus the compressed string becomes `"23321511"`.

Given a positive integer `n`, return *the* `nth` *element of the **count-and-say** sequence*.

 

Original
Java
 **Example 1:** 

 **Input:** n = 4

 **Output:** "1211"

 **Explanation:** 

```
countAndSay(1) = "1"
countAndSay(2) = RLE of "1" = "11"
countAndSay(3) = RLE of "11" = "21"
countAndSay(4) = RLE of "21" = "1211"

```

 **Example 2:** 

 **Input:** n = 1

 **Output:** "1"

 **Explanation:** 

This is the base case.

 

 **Constraints:** 

- `1 <= n <= 30`

 

 **Follow up:** Could you solve it iteratively?

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 79.56%)  
**Memory:** 42.7 MB (beats 36.14%)  
**Submitted:** 2026-12-24T10:18:58.476Z  

```java
class Solution {
    public String countAndSay(int n) {
        String current = "1";

        for (int step = 1; step < n; step++) {
            StringBuilder next = new StringBuilder();
            int len = current.length();
            int i = 0;

            while (i < len) {
                char digit = current.charAt(i);
                int count = 0;

                // Count consecutive matching digits
                while (i < len && current.charAt(i) == digit) {
                    count++;
                    i++;
                }

                next.append(count).append(digit);
            }

            current = next.toString();
        }

        return current;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/count-and-say/)