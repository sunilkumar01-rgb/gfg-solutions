# Nth Term of Product Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer **n** and an array **arr[]** of size **k,** representing the first k terms of a sequence, find the term **F(n)**. Each subsequent term is defined as the product of the previous k terms.

The sequence is defined as follows:

- F(i) = arr[i], for 0 ≤ i < k.
- F(i) = F(i - 1) × F(i - 2) ×... × F(i - k), for i ≥ k.

Here, F(i) represents the term at index i. Since the answer can be very large, return it modulo 109 + 7.

 **Note:** The sequence follows zero-based indexing.

### Examples:
```
Input: n = 5, arr[] = [1, 2]
Output: 32
Explanation: Each term is the product of the previous two terms. The sequence is [1, 2, 2, 4, 8, 32]. Therefore, F5 = 32.
``` ```
Input: n = 5, arr[] = [1, 2, 3]
Output: 648
Explanation: Each term is the product of the previous three terms. The sequence is [1, 2, 3, 6, 36, 648]. Therefore, F5 = 648.
``` ```
Input: n = 7, arr[] = [2, 3]
Output: 408146688
Explanation: The sequence is [2, 3, 6, 18, 108, 1944, 209952, 408146688]. Therefore, F7 = 408146688.
```

## Solution

**Language:** Java  
**Runtime:** 0.42 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T15:49:44.066Z  

```java
import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int findNthTerm(int n, int[] arr) {
        long MOD = 1000000007L;
        int k = arr.length;

        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        // Two-stack technique to maintain sliding window product without division
        // Each entry stores: {value, cumulative_product_in_this_stack}
        Deque<long[]> inStack = new ArrayDeque<>();
        Deque<long[]> outStack = new ArrayDeque<>();

        // Push initial k elements into inStack
        for (int i = 0; i < k; i++) {
            long val = arr[i] % MOD;
            long prod = inStack.isEmpty() ? val : (inStack.peek()[1] * val) % MOD;
            inStack.push(new long[]{val, prod});
        }

        long ans = 0;

        for (int i = k; i <= n; i++) {
            // 1. Calculate product of current window of k elements
            long inProd = inStack.isEmpty() ? 1L : inStack.peek()[1];
            long outProd = outStack.isEmpty() ? 1L : outStack.peek()[1];
            long curr = (inProd * outProd) % MOD;

            if (i == n) {
                ans = curr;
                break;
            }

            // 2. Remove the oldest element from the window
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    long val = inStack.pop()[0];
                    long prod = outStack.isEmpty() ? val : (outStack.peek()[1] * val) % MOD;
                    outStack.push(new long[]{val, prod});
                }
            }
            outStack.pop();

            // 3. Add the newly computed term into the window
            long newInProd = inStack.isEmpty() ? curr : (inStack.peek()[1] * curr) % MOD;
            inStack.push(new long[]{curr, newInProd});
        }

        return (int) ans;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/nth-term-in-product-of-previous-k-terms-series/1)