# Largest Prime Factor

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a number  **n**, your task is to find the largest prime factor of n.

 **Examples:** 

```
Input: n = 5
Output: 5
Explanation: The prime factorization of 5 is just 5. Therefore, the largest prime factor is 5.
```

```
Input: n = 24
Output: 3
Explanation: The prime factorization of 24 is. Among the prime factors (2, 3), the largest is 3.
```

```
Input: n = 13195
Output: 29
Explanation: The prime factorization of 13195 is. The largest prime factor is 29.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-08T17:39:24.333Z  

```java
class Solution {
    static long largestPrimeFactor(int N) {
        long maxPrime = -1;
        long n = N;

        // Step 1: 2 se divide karo jab tak possible ho
        while (n % 2 == 0) {
            maxPrime = 2;
            n /= 2;
        }

        // Step 2: Ab n odd number hai, toh 3 se shuru karke sqrt(n) tak check karo
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                maxPrime = i;
                n /= i;
            }
        }

        // Step 3: Agar n abhi bhi 2 se bada hai, matlab wo khud ek prime number hai
        if (n > 2) {
            maxPrime = n;
        }

        return maxPrime;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-prime-factor2601/1)