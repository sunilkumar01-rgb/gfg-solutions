# Pascal Triangle

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a positive integer  **n**, return the  **nth row of  *pascal's triangle***.
Pascal's triangle is a triangular array of the binomial coefficients formed by summing up the elements of previous row.

 **Examples:** 

```
Input: n = 4
Output: [1, 3, 3, 1]
Explanation: 4th row of pascal's triangle is [1, 3, 3, 1].
```

```
Input: n = 5
Output: [1, 4, 6, 4, 1]
Explanation: 5th row of pascal's triangle is [1, 4, 6, 4, 1].

```

```
Input: n = 1
Output: [1]
Explanation: 1st row of pascal's triangle is [1].
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T04:22:44.421Z  

```java
import java.util.ArrayList;

class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        ArrayList<Integer> ans = new ArrayList<>();

        // nCr formula: C(n-1, i) se row ke elements nikaalo
        long prev = 1;
        ans.add(1); // Pehla element hamesha 1 hota hai

        for (int i = 1; i < n; i++) {
            // Current element = (prev * (n - i)) / i
            long curr = (prev * (n - i)) / i;
            ans.add((int) curr);
            prev = curr;
        }

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pascal-triangle0652/1)