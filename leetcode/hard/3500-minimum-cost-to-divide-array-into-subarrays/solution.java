import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        // 1. Precompute prefix sums for nums and cost using long to prevent overflow
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // 2. dp[i] = minimum cost to partition subarray nums[i ... n - 1]
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[n] = 0; // Base case: empty suffix costs 0

        // 3. Fill DP table backwards from n - 1 down to 0
        for (int i = n - 1; i >= 0; i--) {
            long suffixCostPenalty = (long) k * (prefixCost[n] - prefixCost[i]);

            for (int j = i; j < n; j++) {
                long subCostSum = prefixCost[j + 1] - prefixCost[i];
                long currentSplitCost = prefixNums[j + 1] * subCostSum + suffixCostPenalty + dp[j + 1];

                if (currentSplitCost < dp[i]) {
                    dp[i] = currentSplitCost;
                }
            }
        }

        return dp[0];
    }
}
