# Split into Sorted Subsequences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an **arr** [] of integers, partition the array into the minimum number of subsequences such that every subsequence is strictly decreasing. Return the minimum number of subsequences required.

 **Note:** A subsequence is formed by deleting zero or more elements from the array without changing the relative order of the remaining elements.

 **Examples:** 

```
Input: arr[] = [3, 5, 1, 2]
Output: 2
Explanation: We can split the array into two subsequences. [3, 1], [5, 2] Both are strictly decreasing subsequence.

``` ```
Input: arr[] = [3, 3, 3]
Output: 3
Explanation: We need strictly decreasing subsequences so 3 subsequence is required i.e. [3], [3] and [3].

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T11:59:53.774Z  

```java
import java.util.ArrayList;

class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        ArrayList<Integer> tails = new ArrayList<>();

        for (int x : arr) {
            int low = 0, high = tails.size();
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (tails.get(mid) <= x) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            if (low == tails.size()) {
                tails.add(x);
            } else {
                tails.set(low, x);
            }
        }
        return tails.size();
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/split-into-subsequences/1)