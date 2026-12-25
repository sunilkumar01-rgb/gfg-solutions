# Two water Jug problem

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are at the side of a river. You are given a  **m**  litre jug and a  **n** litre jug. Both the jugs are initially empty. The jugs dont have markings to allow measuring smaller quantities. You have to use the jugs to measure **d** litres of water. Determine the minimum no of operations to be performed to obtain d litres of water in one of the jugs. The operations you can perform are:

- Empty a Jug
- Fill a Jug
- Pour water from one jug to the other until one of the jugs is either empty or full.

 **Examples:** 

```
Input: m = 3, n = 5, d = 4
Output: 6
Explanation: Operations are as follow-
1. Fill up the 5 litre jug.
2. Then fill up the 3 litre jug using 5 litre jug. Now 5 litre jug contains 2 litre water.
3. Empty the 3 litre jug.
4. Now pour the 2 litre of water from 5 litre jug to 3 litre jug.
5. Now 3 litre jug contains 2 litre of water and 5 litre jug is empty.
  Now fill up the 5 litre jug.
6. Now fill one litre of water from 5 litre jug to 3 litre jug. Now we have 4 litre water in 5 litre jug.
``` ```
Input: m = 8, n = 56, d = 46
Output: -1
Explanation: Not possible to fill any one of the jug with 46 litre of water.

```

 **Constraints:** 1 ≤ n, m ≤ 106 1 ≤ d ≤ 106

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T17:18:41.594Z  

```java
class Solution {
    public int minSteps(int m, int n, int d) {
        // Agar target d dono jugs se bada hai, toh measure karna impossible hai
        if (d > Math.max(m, n)) {
            return -1;
        }

        // Agar d, gcd(m, n) se divisible nahi hai, toh bhi impossible hai
        if (d % gcd(m, n) != 0) {
            return -1;
        }

        // Dono tarikon (m -> n aur n -> m) mein se minimum steps return karo
        return Math.min(pour(m, n, d), pour(n, m, d));
    }

    // Helper function: fromCap wale jug se toCap wale jug mein paani transfer karne ke steps
    private int pour(int fromCap, int toCap, int d) {
        int from = fromCap;
        int to = 0;
        int step = 1; // Pehla step: fromCap jug ko fill kiya

        while (from != d && to != d) {
            // Kitna paani transfer kar sakte hain
            int temp = Math.min(from, toCap - to);

            // Paani transfer karo
            to += temp;
            from -= temp;
            step++;

            // Check karo kya target mil gaya
            if (from == d || to == d) {
                break;
            }

            // Agar pehla jug khaali ho gaya, toh use dobara bharo
            if (from == 0) {
                from = fromCap;
                step++;
            }

            // Agar doosra jug full ho gaya, toh use khaali karo
            if (to == toCap) {
                to = 0;
                step++;
            }
        }

        return step;
    }

    // Euclidean algorithm se GCD nikalne ke liye
    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/two-water-jug-problem3402/1)