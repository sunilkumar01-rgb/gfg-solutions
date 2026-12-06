# Count Numbers with Digit 4

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a number  **n**, Return the count of total numbers from  **1**  to  **n**  containing  **4** as a digit.

 **Examples:** 

```
Input: n = 9
Output: 1
Explanation: 4 is the only number between 1 to 9 which contains 4 as a digit.
```

```
Input: n = 44
Output: 9
Explanation: 4, 14, 24, 34, 40, 41, 42, 43 & 44, there are total 9 numbers containing 4 as a digit.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T05:51:59.689Z  

```java
class Solution {
    public static int countNumberswith4(int n) {
        int count = 0;
        for (int i = 1; i <= n; i++) {
            if (containsFour(i)) {
                count++;
            }
        }
        return count;
    }

    private static boolean containsFour(int num) {
        while (num > 0) {
            if (num % 10 == 4) return true;
            num /= 10;
        }
        return false;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-numbers-containing-43022/1)