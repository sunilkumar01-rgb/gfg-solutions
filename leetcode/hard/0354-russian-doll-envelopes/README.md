# Russian Doll Envelopes

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a 2D array of integers `envelopes` where `envelopes[i] = [wi, hi]` represents the width and the height of an envelope.

One envelope can fit into another if and only if both the width and height of one envelope are greater than the other envelope's width and height.

Return *the maximum number of envelopes you can Russian doll (i.e., put one inside the other)*.

 **Note:** You cannot rotate an envelope.

 

Original
Java
 **Example 1:** 

```
Input: envelopes = [[5,4],[6,4],[6,7],[2,3]]
Output: 3
Explanation: The maximum number of envelopes you can Russian doll is 3 ([2,3] => [5,4] => [6,7]).

```

 **Example 2:** 

```
Input: envelopes = [[1,1],[1,1],[1,1]]
Output: 1

```

 

 **Constraints:** 

- `1 <= envelopes.length <= 105`
- `envelopes[i].length == 2`
- `1 <= wi, hi <= 105`

## Solution

**Language:** Java  
**Runtime:** 37 ms (beats 96.81%)  
**Memory:** 99.6 MB (beats 32.29%)  
**Submitted:** 2027-01-02T17:15:47.324Z  

```java
import java.util.Arrays;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);

        int[] tails = new int[envelopes.length];
        int len = 0;

        for (int[] env : envelopes) {
            int h = env[1];
            int idx = Arrays.binarySearch(tails, 0, len, h);
            if (idx < 0) idx = -(idx + 1);
            tails[idx] = h;
            if (idx == len) len++;
        }
        return len;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/russian-doll-envelopes/)