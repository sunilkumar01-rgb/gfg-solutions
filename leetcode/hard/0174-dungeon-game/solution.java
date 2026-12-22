import java.util.Arrays;

class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // Pad with an extra row and column set to INF
        int[][] dp = new int[m + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Base cases: need at least 1 HP after saving the princess
        dp[m][n - 1] = 1;
        dp[m - 1][n] = 1;

        // Fill table backwards from bottom-right to top-left
        for (int r = m - 1; r >= 0; r--) {
            for (int c = n - 1; c >= 0; c--) {
                int minNextHP = Math.min(dp[r + 1][c], dp[r][c + 1]);
                dp[r][c] = Math.max(1, minNextHP - dungeon[r][c]);
            }
        }

        return dp[0][0];
    }
}
