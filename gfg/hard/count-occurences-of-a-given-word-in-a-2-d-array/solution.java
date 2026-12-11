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
