# Maximum Performance of a Team

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given two integers `n` and `k` and two integer arrays `speed` and `efficiency` both of length `n`. There are `n` engineers numbered from `1` to `n`. `speed[i]` and `efficiency[i]` represent the speed and efficiency of the `ith` engineer respectively.

Choose  **at most**  `k` different engineers out of the `n` engineers to form a team with the maximum  **performance**.

The performance of a team is the sum of its engineers' speeds multiplied by the minimum efficiency among its engineers.

Return  *the maximum performance of this team*. Since the answer can be a huge number, return it  **modulo**  `109 + 7`.

 

Original
Java
 **Example 1:** 

```
Input: n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 2
Output: 60
Explanation: 
We have the maximum performance of the team by selecting engineer 2 (with speed=10 and efficiency=4) and engineer 5 (with speed=5 and efficiency=7). That is, performance = (10 + 5) * min(4, 7) = 60.

```

 **Example 2:** 

```
Input: n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 3
Output: 68
Explanation:
This is the same example as the first but k = 3. We can select engineer 1, engineer 2 and engineer 5 to get the maximum performance of the team. That is, performance = (2 + 10 + 5) * min(5, 4, 7) = 68.

```

 **Example 3:** 

```
Input: n = 6, speed = [2,10,3,1,5,8], efficiency = [5,4,3,9,7,2], k = 4
Output: 72

```

 

 **Constraints:** 

- 1 <= k <= n <= 105
- speed.length == n
- efficiency.length == n
- 1 <= speed[i] <= 105
- 1 <= efficiency[i] <= 108

## Solution

**Language:** Java  
**Runtime:** 43 ms (beats 36.04%)  
**Memory:** 69.9 MB (beats 5.30%)  
**Submitted:** 2026-11-28T17:11:37.758Z  

```java
import java.util.*;

class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] engineers = new int[n][2];
        for (int i = 0; i < n; i++) {
            engineers[i] = new int[]{efficiency[i], speed[i]};
        }
        
        // Efficiency ke descending order me sort karo
        Arrays.sort(engineers, (a, b) -> b[0] - a[0]);
        
        // Min-heap me speeds store karenge
        PriorityQueue<Integer> pq = new PriorityQueue<>(k, (a, b) -> a - b);
        long teamSpeed = 0;
        long maxPerf = 0;
        long MOD = 1000000007;
        
        for (int[] eng : engineers) {
            int eff = eng[0];
            int spd = eng[1];
            
            // Agar team size k se bada ho jaye, toh sabse slow engineer ko hatao
            if (pq.size() == k) {
                teamSpeed -= pq.poll();
            }
            pq.add(spd);
            teamSpeed += spd;
            
            maxPerf = Math.max(maxPerf, teamSpeed * eff);
        }
        
        return (int) (maxPerf % MOD);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-performance-of-a-team/)