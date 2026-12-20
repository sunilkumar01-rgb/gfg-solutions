# Surrounded Regions

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an `m x n` matrix `board` containing **letters** `'X'` and `'O'`, **capture regions** that are **surrounded** :

- **Connect** : A cell is connected to adjacent cells horizontally or vertically.
- **Region** : To form a region **connect every** `'O'` cell.
- **Surround** : A region is surrounded if none of the `'O'` cells in that region are on the edge of the board. Such regions are **completely enclosed** by `'X'` cells.

To capture a **surrounded region**, replace all `'O'`s with `'X'`s **in-place** within the original board. You do not need to return anything.

 

Original
Java
 **Example 1:** 

 **Input:** board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]

 **Output:** [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]

 **Explanation:** 

In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot be surrounded.

 **Example 2:** 

 **Input:** board = [["X"]]

 **Output:** [["X"]]

 

 **Constraints:** 

- `m == board.length`
- `n == board[i].length`
- `1 <= m, n <= 200`
- `board[i][j]` is `'X'` or `'O'`.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 83.52%)  
**Memory:** 47.1 MB (beats 70.45%)  
**Submitted:** 2026-12-20T18:09:35.799Z  

```java
class Solution {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;

        // 1. Mark all 'O's connected to the left and right borders as safe ('#')
        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') dfs(board, r, 0);
            if (board[r][n - 1] == 'O') dfs(board, r, n - 1);
        }

        // 2. Mark all 'O's connected to the top and bottom borders as safe ('#')
        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') dfs(board, 0, c);
            if (board[m - 1][c] == 'O') dfs(board, m - 1, c);
        }

        // 3. Flip captured 'O's to 'X', and restore safe '#'s back to 'O'
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != 'O') {
            return;
        }

        board[r][c] = '#'; // Temporarily mark as border-connected (safe)

        dfs(board, r + 1, c);
        dfs(board, r - 1, c);
        dfs(board, r, c + 1);
        dfs(board, r, c - 1);
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/surrounded-regions/)