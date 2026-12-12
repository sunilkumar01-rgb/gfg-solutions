# Nth Catalan Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a number n, the task is to find the nth catalan number.  Catalan Number for n is equal to the number of expressions containing n pairs of parenthesis that are correctly matched, i.e., for each of the n(' there exist n ')' on there right and vice versa. 

The first few Catalan numbers for n = 0, 1, 2, 3, … are 1, 1, 2, 5, 14, 42, 132, 429, 1430, 4862, …

 **Examples:** 

```
Input: n = 3
Output: 5
Explanation: Possible expressions are, ((())), (()()), ()(()), (())(), ()()()

```

```
Input: n = 4
Output: 14
Explanation: There are total 14 valid combinations which can be formed using 4 parenthesis.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:10:55.141Z  

```java
class Solution {
    public static int findCatalan(int n) {
        // dp[i] store karega i-th Catalan number
        // Constraints n <= 19 hain, isliye answer int ki limit (2^31 - 1) me fit ho jayega.
        int[] dp = new int[n + 1];
        dp[0] = 1; // Base case
        if (n > 0) dp[1] = 1;

        // Recursive formula: C(n) = sum( C(i) * C(n-1-i) ) for i = 0 to n-1
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
            }
        }

        return dp[n];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-catalan-number0817/1)