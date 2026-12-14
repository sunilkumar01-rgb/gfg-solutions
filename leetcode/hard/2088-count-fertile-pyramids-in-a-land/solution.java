class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        // 1. Count upward-pointing pyramids
        int total = countHelper(grid, m, n);
        
        // 2. Flip the grid upside down to count inverse pyramids using the same logic
        int[][] reversedGrid = new int[m][n];
        for (int i = 0; i < m; i++) {
            reversedGrid[i] = grid[m - 1 - i];
        }
        
        total += countHelper(reversedGrid, m, n);
        
        return total;
    }

    private int countHelper(int[][] grid, int m, int n) {
        // dp[i][j] stores the max height of a pyramid with apex at (i, j)
        int[][] dp = new int[m][n];
        int count = 0;

        // Copy the original grid values into dp
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = grid[i][j];
            }
        }

        // Start from second-to-last row and move upward
        // Columns 0 and n-1 cannot be the apex of a pyramid of height >= 2
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {
                if (dp[i][j] == 1) {
                    int minBelow = Math.min(dp[i + 1][j - 1], 
                                   Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                    
                    dp[i][j] = 1 + minBelow;
                    
                    // Add (height - 1) because height 1 is just a single cell (invalid)
                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}
