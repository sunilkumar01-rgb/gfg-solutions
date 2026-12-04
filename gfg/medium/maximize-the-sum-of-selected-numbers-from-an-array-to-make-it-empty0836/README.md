# Sum of Largests Removed

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array  **arr[]**  of n integers, perform the following operation repeatedly until the array is empty:

- Find the largest number x currently remaining in the array.
- Add x to your total sum.
- Remove one occurrence of x from the array.
- If x - 1 exists in the array, remove one occurrence of it as well.

Return the final total sum.

 **Examples:** 

```
Input: arr[] = [1, 2, 2, 2, 3, 4]
Output: 10
Explanation: We select 4, so 4 and 3 are deleted leaving us with [1,2,2,2]. Then we select 2, so 2 & 1 are deleted. We are left with [2,2]. We select 2 in next two steps, thus the sum is 4+2+2+2=10.

```

```
Input: arr[] = [1, 2, 3]
Output: 4
Explanation: We select 3, so 3 and 2 are deleted leaving us with [1]. Then we select 1, 0 doesn't exist so we delete 1. thus the sum is 3+1=4.

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T17:50:47.478Z  

```java
import java.util.Arrays;

class Solution {
    public int maximizeSum(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;
        int maxSum = 0;

        // Ek visited/frequency array banao values ke liye
        // Max value 1000 (ya max element) tak
        int maxVal = arr[n - 1];
        int[] freq = new int[maxVal + 1];

        for (int num : arr) {
            freq[num]++;
        }

        // Descending order me traverse karo
        for (int i = n - 1; i >= 0; i--) {
            int num = arr[i];
            if (freq[num] > 0) {
                maxSum += num;
                freq[num]--;
                // num-1 ko bhi delete karna hai
                if (num - 1 >= 0 && freq[num - 1] > 0) {
                    freq[num - 1]--;
                }
            }
        }

        return maxSum;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/maximize-the-sum-of-selected-numbers-from-an-array-to-make-it-empty0836/1)