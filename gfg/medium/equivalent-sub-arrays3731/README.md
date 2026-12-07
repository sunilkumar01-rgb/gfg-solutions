# Subarrays Covering All Distinct

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array  **arr[]**. Count the number of subarrays whose count of distinct is exactly the same as the count of distinct in the entire array.

 **Examples:** 

```
Input: arr[] = [2, 1, 3, 2, 3]
Output: 5
Explanation:
The entire array contains 3 distinct elements: [1, 2, 3].
The subarrays that also contain all 3 distinct elements are:
arr[0..2] = [2, 1, 3]
arr[0..3] = [2, 1, 3, 2]
arr[0..4] = [2, 1, 3, 2, 3]
arr[1..3] = [1, 3, 2]
arr[1..4] = [1, 3, 2, 3]
Hence, the total number of such subarrays is 5.
```

```
Input: arr[] = [2, 4, 4, 2, 4]
Output: 9
Explanation: The entire array contains 2 distinct elements: [2, 4]. 
Therefore, we need to count all subarrays that contain both 2 and 4.
The valid subarrays are:
arr[0..1] = [2, 4]
arr[0..2] = [2, 4, 4]
arr[0..3] = [2, 4, 4, 2]
arr[0..4] = [2, 4, 4, 2, 4]
arr[1..3] = [4, 4, 2]
arr[1..4] = [4, 4, 2, 4]
arr[2..3] = [4, 2]
arr[2..4] = [4, 2, 4]
arr[3..4] = [2, 4]
Hence, the total number of such subarrays is 9.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-07T13:23:25.095Z  

```java
import java.util.HashMap;

class Solution {
    public int countAllDistinct(int[] arr) {
        int n = arr.length;

        // Step 1: Poore array me total distinct elements nikaalo
        HashMap<Integer, Integer> totalMap = new HashMap<>();
        for (int num : arr) {
            totalMap.put(num, 1);
        }
        int totalDistinct = totalMap.size();

        // Step 2: Sliding window se valid subarrays count karo
        HashMap<Integer, Integer> window = new HashMap<>();
        long count = 0; // Count bada ho sakta hai, isliye long use kiya
        int left = 0;

        for (int right = 0; right < n; right++) {
            window.put(arr[right], window.getOrDefault(arr[right], 0) + 1);

            // Jab window me totalDistinct ke barabar distinct elements ho jayein
            while (window.size() == totalDistinct) {
                // Is 'right' se aage ke saare subarrays valid hain
                count += (n - right);

                // Left se window ko shrink karo
                window.put(arr[left], window.get(arr[left]) - 1);
                if (window.get(arr[left]) == 0) {
                    window.remove(arr[left]);
                }
                left++;
            }
        }

        return (int) count;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/equivalent-sub-arrays3731/1)