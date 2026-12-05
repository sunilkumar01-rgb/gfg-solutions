# Celebrity Problem

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Consider a party being organized by some people. A celebrity is a person who is known to all but does not know anyone at the party. 

- A square matrix mat[][] is used to represent people at the party such that if an element of row i and column j is set to 1 it means ith person knows jth person.
- You need to return index of the celebrity in the party.
- If the celebrity does not exist, return -1.

 **Note:**  Follow 0-based indexing.

 **Examples:** 

```
Input: mat[][] = [[1, 1, 0], [0, 1, 0], [0, 1, 1]]
Output: 1
Explanation: 0th and 2nd person both know 1st person and 1st person does not know anyone. Therefore, 1 is the celebrity person.
```

```
Input: mat[][] = [[1, 1], [1, 1]]
Output: -1
Explanation: Since both the people at the party know each other. Hence none of them is a celebrity person.
```

```
Input: mat[][] = [[1]]
Output: 0
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T10:15:18.990Z  

```java
class Solution {
    public int celebrity(int mat[][]) {
        int n = mat.length;
        int candidate = 0;

        // Step 1: Ek potential candidate dhundho (2 pointer approach)
        for (int i = 1; i < n; i++) {
            if (mat[candidate][i] == 1) {
                candidate = i;
            }
        }

        // Step 2: Verify karo ki wo sach me celebrity hai ya nahi
        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                // Agar candidate kisi ko jaanta hai YA koi candidate ko nahi jaanta
                if (mat[candidate][i] == 1 || mat[i][candidate] == 0) {
                    return -1;
                }
            }
        }

        return candidate;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/the-celebrity-problem/1)