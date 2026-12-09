# Maximum Population Year

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a 2D integer array `logs` where each `logs[i] = [birthi, deathi]` indicates the birth and death years of the `ith` person.

The  **population**  of some year `x` is the number of people alive during that year. The `ith` person is counted in year `x`'s population if `x` is in the  **inclusive**  range `[birthi, deathi - 1]`. Note that the person is  **not**  counted in the year that they die.

Return  *the  **earliest**  year with the  **maximum population***.

 

Original
Java
 **Example 1:** 

```
Input: logs = [[1993,1999],[2000,2010]]
Output: 1993
Explanation: The maximum population is 1, and 1993 is the earliest year with this population.

```

 **Example 2:** 

```
Input: logs = [[1950,1961],[1960,1971],[1970,1981]]
Output: 1960
Explanation: 
The maximum population is 2, and it had happened in years 1960 and 1970.
The earlier year between them is 1960.
```

 

 **Constraints:** 

- 1 <= logs.length <= 100
- 1950 <= birthi < deathi <= 2050

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 42.8 MB (beats 73.68%)  
**Submitted:** 2026-12-09T14:04:56.878Z  

```java
class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] years = new int[2051]; // 1950 se 2050 tak
        
        for (int[] log : logs) {
            years[log[0]]++; // Birth par +1
            years[log[1]]--; // Death par -1 (kyunki death wale saal me wo alive nahi hai)
        }
        
        int maxAlive = 0;
        int maxYear = 1950;
        int currentAlive = 0;
        
        for (int i = 1950; i <= 2050; i++) {
            currentAlive += years[i];
            if (currentAlive > maxAlive) {
                maxAlive = currentAlive;
                maxYear = i;
            }
        }
        return maxYear;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-population-year/)