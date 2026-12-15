class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxes = new boolean[9][9];

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') continue;

                // Convert char '1'-'9' to 0-based index 0-8
                int num = board[r][c] - '1';
                // Map (r, c) to its 3x3 box index (0 to 8)
                int boxIdx = (r / 3) * 3 + (c / 3);

                // If number already exists in the same row, column, or 3x3 box
                if (rows[r][num] || cols[c][num] || boxes[boxIdx][num]) {
                    return false;
                }

                rows[r][num] = true;
                cols[c][num] = true;
                boxes[boxIdx][num] = true;
            }
        }

        return true;
    }
}
