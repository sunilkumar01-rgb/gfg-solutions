# All Divisors of Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n,** return all the divisors of n in the ascending order.    **Examples:** 

```
Input: n = 20
Output: 1 2 4 5 10 20
Explanation: 20 is completely divisible by 1, 2, 4, 5, 10 and 20.

``` ```
Input: n = 21191
Output: 1 21191
Explanation: As 21191 is a prime number, it has only 2 factors(1 and the number itself).
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-24T09:59:39.942Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        ArrayList<Integer> smallDivisors = new ArrayList<>();
        ArrayList<Integer> largeDivisors = new ArrayList<>();

        // Loop from 1 to sqrt(n)
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                smallDivisors.add(i);
                // Avoid adding sqrt(n) twice for perfect squares
                if (i != n / i) {
                    largeDivisors.add(n / i);
                }
            }
        }

        // Append larger divisors in reverse order to maintain ascending order
        for (int i = largeDivisors.size() - 1; i >= 0; i--) {
            smallDivisors.add(largeDivisors.get(i));
        }

        return smallDivisors;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/all-divisors-of-a-number/1)