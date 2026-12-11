# Word Search - Count Occurrences with 4 Directions

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a 2D grid  **mat[][]**  of size  **n × m**  consisting of characters and a string  **word**, find the total number of occurrences of the word in the grid.

- The word can be formed by moving to adjacent cells in four directions (up, down, left, right), and the path may bend at 90-degree turns.
- Each cell can be used at most once in a single occurrence.

 **Examples:** 

```
Input: mat[][] = {{S,N,B,S,N},{B,A,K,E,A},{B,K,B,B,K},{S,E,B,S,E}}, word = "SNAKES"
Output: 3
Explanation: The word "SNAKES" occurs 3 times in the matrix.
 
```

```
Input: mat[][] = {{c,a,t},{a,p,c},{t,t,a}}, word = "cat"
Output: 3
Explanation: The word "cat" occurs 3 times in the matrix.

```

 **Constraints:** 
1 ≤ n, m ≤ 50
1 ≤ l ≤ 15,  Where l is the length of the word.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-11T04:27:16.706Z  

```java
class Solution {
    public int countOccurrence(char[][] mat, String word) {
        int n = mat.length;
        int m = mat[0].length;
        int totalOccurrences = 0;

        // Start a DFS search from every cell in the grid
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (mat[r][c] == word.charAt(0)) {
                    totalOccurrences += dfs(mat, word, r, c, 0);
                }
            }
        }

        return totalOccurrences;
    }

    private int dfs(char[][] mat, String word, int r, int c, int idx) {
        // Check grid boundaries and if current cell matches the needed character
        if (r < 0 || r >= mat.length || c < 0 || c >= mat[0].length || mat[r][c] != word.charAt(idx)) {
            return 0;
        }

        // If we matched the last character of the word, return 1 valid occurrence
        if (idx == word.length() - 1) {
            return 1;
        }

        // Save original character and mark cell as visited
        char temp = mat[r][c];
        mat[r][c] = '#';

        // Explore all 4 directions: Down, Up, Right, Left
        int count = 0;
        count += dfs(mat, word, r + 1, c, idx + 1);
        count += dfs(mat, word, r - 1, c, idx + 1);
        count += dfs(mat, word, r, c + 1, idx + 1);
        count += dfs(mat, word, r, c - 1, idx + 1);

        // Backtrack: restore the original character
        mat[r][c] = temp;

        return count;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/count-occurences-of-a-given-word-in-a-2-d-array/1)