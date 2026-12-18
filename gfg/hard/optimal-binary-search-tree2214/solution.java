class Solution {
    public int minCost(int keys[], int freq[]) {
        int n = keys.length;

        // 1. Precompute prefix sums of frequencies for O(1) range sum queries
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + freq[i];
        }

        // dp[i][j] = minimum search cost for keys from index i to j
        int[][] dp = new int[n][n];

        // 2. Base case: subarrays of length 1 have cost equal to their own frequency (level 1)
        for (int i = 0; i < n; i++) {
            dp[i][i] = freq[i];
        }

        // 3. Build solutions for subarray lengths from 2 up to n
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                // Total frequency of all keys in range [i ... j]
                int freqSum = prefix[j + 1] - prefix[i];

                // Try every key 'r' in [i ... j] as the root
                for (int r = i; r <= j; r++) {
                    int leftCost = (r > i) ? dp[i][r - 1] : 0;
                    int rightCost = (r < j) ? dp[r + 1][j] : 0;

                    int totalCost = leftCost + rightCost + freqSum;
                    dp[i][j] = Math.min(dp[i][j], totalCost);
                }
            }
        }

        return dp[0][n - 1];
    }
}
