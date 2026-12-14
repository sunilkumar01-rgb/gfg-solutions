# Subarrays With Equal 1s And 0s

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr[]**  containing 0s and 1s. Count the number of subarrays having equal number of 0s and 1s.

 **Examples:** 

```
Input: arr[] = [1, 0, 0, 1, 0, 1, 1]
Output: 8
Explanation: The index range for the 8 sub-arrays are: (0, 1), (2, 3), (0, 3), (3, 4), (4, 5),(2, 5), (0, 5), (1, 6)
```

```
Input: arr[] = [1, 1, 1, 1, 0]
Output: 1
Explanation: The index range for the subarray is (3,4).
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T15:56:22.105Z  

```java
import java.util.HashMap;

class Solution {
    public int countSubarray(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Base case: prefixSum 0 has occurred once before the array starts
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            // Treat 0 as -1 and 1 as +1
            prefixSum += (num == 0) ? -1 : 1;

            // If this prefixSum was seen before, add its frequency to total count
            if (map.containsKey(prefixSum)) {
                count += map.get(prefixSum);
            }

            // Record/update the frequency of the current prefixSum
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-subarrays-with-equal-number-of-1s-and-0s-1587115620/1)