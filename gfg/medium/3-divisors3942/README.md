# 3 Divisors

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array  **queries[]**, where each element represents a query value n. For every n in the array, determine how many numbers less than or equal to n have  **exactly 3**  divisors.

 **Examples:** 

```
Input: queries[] = [6]
Output: [1]
Explanation: There is only one number 4 which has exactly three divisors 1, 2 and 4 and less than equal to 6.
```

```
Input: query[] = [3, 10]
Output: [0, 2]
Explanation: For query[0], the answer is 0. For query[1], there are two numbers 4 and 9 having exactly 3 divisors.
```

 **Constraints :** 
1 ≤ q ≤ 103, where q is number of elements in the queries.
1 ≤ queries[i] ≤ 109

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-28T17:08:44.355Z  

```java
import java.util.*;

class Solution {
    public List<Integer> threeDivisors(List<Integer> query) {
        List<Integer> ans = new ArrayList<>();
        if (query.isEmpty()) return ans;

        // Find max N to precompute primes
        int maxN = 0;
        for (int num : query) {
            maxN = Math.max(maxN, num);
        }

        // Sieve of Eratosthenes for primes up to sqrt(maxN)
        int limit = (int) Math.sqrt(maxN);
        boolean[] isPrime = new boolean[limit + 1];
        Arrays.fill(isPrime, true);
        if (limit >= 0) isPrime[0] = false;
        if (limit >= 1) isPrime[1] = false;

        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count primes for each query
        for (int num : query) {
            int count = 0;
            int maxPrime = (int) Math.sqrt(num);
            for (int i = 2; i <= maxPrime; i++) {
                if (isPrime[i]) {
                    count++;
                }
            }
            ans.add(count);
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/3-divisors3942/1)