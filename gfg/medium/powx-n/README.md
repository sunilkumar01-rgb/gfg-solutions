# Implement Pow

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Implement the function **power(b, e)**, which calculates **b** raised to the power of **e** (i.e. be).

 **Examples:** 

```
Input: b = 3.00000, e = 5
Output: 243.00000
``` ```
Input: b = 0.55000, e = 3
Output: 0.16638
``` ```
Input: b = -0.67000, e = -7
Output: -16.49971
```

 **Constraints:** 

-100.0 < b < 100.0 -109 <= e <= 109 Either b is not zero or e > 0. -104 <= be <= 104

## Solution

**Language:** Java  
**Runtime:** 0.28 s  
**Memory:** N/A  
**Submitted:** 2026-12-23T16:07:38.697Z  

```java
class Solution {
    double power(double b, int e) {
        long exp = e;
        if (exp < 0) {
            b = 1.0 / b;
            exp = -exp;
        }

        double result = 1.0;
        while (exp > 0) {
            // If current bit of exponent is 1, multiply result by current base
            if ((exp & 1) == 1) {
                result *= b;
            }
            b *= b;     // Square the base
            exp >>= 1;  // Divide exponent by 2
        }

        return result;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/powx-n/1)