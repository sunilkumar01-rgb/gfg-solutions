# Minimum Days to Make m Bouquets

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

In a row of flowers, each flower blooms on a specific day. Given an integer array  **arr[]**, where  **arr[i]**  denotes the day on which the flower at position **i**  blooms.

To make a bouquet, you need to collect  **k**  adjacent flowers that have already bloomed. Each flower can be used in at most one bouquet.

Find the  **minimum**  number of days required to make  **m**  bouquets. If it is impossible to do so, return  **-1**.

#### Examples:

```
Input: arr[] = [3, 4, 2, 7, 13, 8, 5], m = 3, k = 2
Output: 8
Explanation: We need to make 3 bouquets, each consisting of 2 adjacent flowers.
-> By day 8, all flowers have bloomed except the flower at position 5 (1-indexed).
-> Form the 1st bouquet using the first 2 flowers.
-> Form the 2nd bouquet using the next 2 flowers.
-> Form the 3rd bouquet using the last 2 flowers.
```

```
Input: arr[] = [5, 5, 5, 5, 10, 5, 5], m = 2, k = 3,
Output: 10
Explanation: We need to make 2 bouquets, each consisting of 3 adjacent flowers.
-> By day 5, all flowers have bloomed except the flower at position 5 (1-indexed).
-> We can form the 1st bouquet using the first 3 bloomed flowers.
-> It is not possible to form the 2nd bouquet now.
-> By day 10, all the flowers have bloomed.
-> We can then form 2 bouquets, each consisting of 3 adjacent flowers.
```

```
Input: m = 3, k = 2, arr[] = [1, 10, 3, 10, 2]
Output: -1
Explanation: We need to make 3 bouquets, each consisting of 2 flowers.
-> This requires a total of 6 flowers.
-> There are only 5 flowers available.
-> Therefore, it is impossible to make the required bouquets.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-12T17:16:46.349Z  

```java
class Solution {
    public int minDaysBloom(int[] arr, int k, int m) {
        int n = arr.length;

        // Agar total flowers se zyada chahiye, toh possible nahi hai
        if ((long) m * k > n) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Min aur max bloom days nikaalo (Binary Search ka range)
        for (int day : arr) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(arr, k, m, mid)) {
                ans = mid;
                high = mid - 1; // Try to find smaller day
            } else {
                low = mid + 1; // Need more days
            }
        }

        return ans;
    }

    private boolean isPossible(int[] arr, int k, int m, int day) {
        int bouquets = 0;
        int adjacentFlowers = 0;

        for (int bloomDay : arr) {
            if (bloomDay <= day) {
                adjacentFlowers++;
                // Agar k adjacent flowers mil gaye, toh 1 bouquet ban gaya
                if (adjacentFlowers == k) {
                    bouquets++;
                    adjacentFlowers = 0;
                }
            } else {
                // Agar bloom nahi hua, toh sequence break ho gaya
                adjacentFlowers = 0;
            }
        }

        return bouquets >= m;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/minimum-days-to-make-m-bouquets/1)