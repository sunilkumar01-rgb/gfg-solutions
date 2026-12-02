# max-circular-subarray-sum-1587115620

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T17:18:38.678Z  

```java
class Solution {
    public int maxCircularSum(int[] arr) {
        int n = arr.length;
        int total = arr[0];

        int maxKadane = arr[0], currMax = arr[0];
        int minKadane = arr[0], currMin = arr[0];

        for (int i = 1; i < n; i++) {
            currMax = Math.max(arr[i], currMax + arr[i]);
            maxKadane = Math.max(maxKadane, currMax);

            currMin = Math.min(arr[i], currMin + arr[i]);
            minKadane = Math.min(minKadane, currMin);

            total += arr[i];
        }

        if (maxKadane < 0) return maxKadane;

        return Math.max(maxKadane, total - minKadane);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/max-circular-subarray-sum-1587115620/1)