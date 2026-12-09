# Word in Grid - All Occurrences

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a 2D grid  **mat[][]**  of size **n × m**  consisting of characters and a string  **word**, find all starting positions where the word occurs in the grid.

- The word can be formed from any cell by moving in any of the 8 directions (2 horizontal, 2 vertical, and 4 diagonal) in a straight line without changing direction.
- Each cell can be used at most once per occurrence.
- Return all unique starting coordinates in lexicographically smallest order.

 **Examples :** 

```
Input: mat[][] = [[a,b,a,b],[a,b,e,b],[e,b,e,b]], word = "abe"
Output: [[0, 0], [0, 2], [1, 0]]
Explanation: From (0, 0) we can find "abe" in right-down diagonal. From (0, 2) we can find "abe" in left-down diagonal. From (1, 0) we can find "abe" in horizontally right direction.

```

```
Input: mat[][] = [[G,E,E,K,S,F,O,R,G,E,E,K,S], [G,E,E,K,S,Q,U,I,Z,G,E,E,K], [I,D,E,Q,A,P,R,A,C,T,I,C,E]], word = "GEEKS"
Output: [[0, 0], [0, 8], [1, 0]]
Explanation: From (0, 0) we can find "GEEKS" horizontally right. From (0, 8) we can find "GEEKS" horizontally right. From (1, 0) we can find "GEEKS" horizontally right. 

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-09T14:13:19.265Z  

```java
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Arrays;

class Solution {
    public ArrayList<ArrayList<Integer>> searchWord(char[][] mat, String word) {
        int n = mat.length;
        int m = mat[0].length;

        // Lexicographically smallest order ke liye rows aur cols sort karenge (list of lists)
        HashSet<String> set = new HashSet<>();

        // 8 Directions
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == word.charAt(0)) {
                    for (int dir = 0; dir < 8; dir++) {
                        int x = i, y = j, k;
                        for (k = 1; k < word.length(); k++) {
                            int nx = x + dx[dir];
                            int ny = y + dy[dir];

                            // Boundary aur character check
                            if (nx < 0 || nx >= n || ny < 0 || ny >= m || mat[nx][ny] != word.charAt(k)) {
                                break;
                            }
                            x = nx;
                            y = ny;
                        }

                        // Agar poora word match ho gaya
                        if (k == word.length()) {
                            set.add(i + "," + j);
                            break; // Ek starting point se ek hi baar add karenge
                        }
                    }
                }
            }
        }

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for (String pos : set) {
            String[] parts = pos.split(",");
            ans.add(new ArrayList<>(Arrays.asList(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]))));
        }

        // Output ko lexicographically sort karo (row ke hisaab se, fir col ke hisaab se)
        Collections.sort(ans, (a, b) -> {
            if (!a.get(0).equals(b.get(0))) {
                return a.get(0) - b.get(0);
            }
            return a.get(1) - b.get(1);
        });

        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/find-the-string-in-grid0111/1)