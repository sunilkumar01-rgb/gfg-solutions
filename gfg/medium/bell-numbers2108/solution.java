class Solution {
    public int bellNumber(int n) {
        int MOD = 1000000007;

        // Bell Triangle (Aitken's array) banane ke liye DP
        int[][] dp = new int[n + 1][n + 1];
        dp[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            // Har row ka pehla element pichli row ke aakhri element ke barabar hota hai
            dp[i][0] = dp[i - 1][i - 1];

            for (int j = 1; j <= i; j++) {
                // Current element = left element + upar-left (diagonal) element
                dp[i][j] = (dp[i][j - 1] + dp[i - 1][j - 1]) % MOD;
            }
        }

        // Nth Bell number, Nth row ka pehla element hota hai
        return dp[n][0];
    }
}