# Sort by Set Bit Count

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array  **arr[]**  of integers, sort the array (in descending order) according to count of set bits in binary representation of array elements. 

 **Note:**  For integers having same number of set bits in their binary representation, sort according to their position in the original array i.e., a stable sort.

 **Examples:** 

```
Input: arr[] = [5, 2, 3, 9, 4, 6, 7, 15, 32]
Output: [15, 7, 5, 3, 9, 6, 2, 4, 32]
Explanation: The integers in their binary representation are:
15 - 1111
7  - 0111
5  - 0101
3  - 0011
9  - 1001
6  - 0110
2  - 0010
4  - 0100
32 - 10000
hence the non-increasing sorted order is: [15], [7], [5, 3, 9, 6], [2, 4, 32]
```

```
Input: arr[] = [1, 2, 3, 4, 5, 6]
Output: [3, 5, 6, 1, 2, 4]
Explanation: The integers in their binary representation are:
3  - 0011
5  - 0101
6  - 0110
1  - 0001
2  - 0010
4  - 0100
hence the non-increasing sorted order is: [3, 5, 6], [1, 2, 4]
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T06:08:07.083Z  

```java
import java.util.ArrayList;
import java.util.Collections;

class Solution {
    ArrayList<Integer> sortBySetBitCount(int[] arr) {
        // 1. Transfer elements from int[] to ArrayList<Integer>
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        for (int num : arr) {
            list.add(num);
        }

        // 2. Sort descending by set bit count (Collections.sort is stable)
        Collections.sort(list, (a, b) -> Integer.compare(Integer.bitCount(b), Integer.bitCount(a)));

        return list;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/sort-by-set-bit-count1153/1)