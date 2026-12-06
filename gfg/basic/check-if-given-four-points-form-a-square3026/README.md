# Check if  Four Points Form a Square

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an 2D array points[][] which represents coordinates of four points in a plane. Find if the four points can form a square or not. Return true if they form a square else return false.

 **Examples :** 

```
Input: points[] = [[0, 0], [0, 1], [1, 0], [1, 1]]
Output: true
Explanation: These points form a square which can be clearly seen in the below image.

```

```
Input: points[] = [[0, 0], [1, 1], [1, 0], [0, 2]]
Output: false
Explanation: These four points do not form a square.

```

 **Constraints:** 
0 ≤ X-coordinate, Y-coordinate ≤ 105

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T05:52:27.872Z  

```java
import java.util.Arrays;

class Solution {
    static boolean isSquare(int[][] points) {
        // Har point se baaki points ki distances nikaalo
        long[] distances = new long[6];
        int idx = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                long dx = points[i][0] - points[j][0];
                long dy = points[i][1] - points[j][1];
                distances[idx++] = dx * dx + dy * dy;
            }
        }

        // Distances ko sort karo
        Arrays.sort(distances);

        // Square ke liye: 4 sides equal (non-zero) aur 2 diagonals equal
        // d1, d2, d3, d4 sides hain; d5, d6 diagonals
        return distances[0] > 0 && 
               distances[0] == distances[1] && 
               distances[1] == distances[2] && 
               distances[2] == distances[3] && 
               distances[4] == distances[5];
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/check-if-given-four-points-form-a-square3026/1)