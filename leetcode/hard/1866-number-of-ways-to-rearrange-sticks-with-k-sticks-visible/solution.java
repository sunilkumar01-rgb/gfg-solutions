class Solution {
    public int rearrangeSticks(int n, int k) {
        long MOD = 1000000007;
        // dp[i][j] = i sticks me se j visible sticks banane ke tarike
        long[][] dp = new long[n + 1][k + 1];
        dp[0][0] = 1;
        
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= Math.min(i, k); j++) {
                // 1. Sabse badi stick ko pehle rakho (j-1 visible bache) -> dp[i-1][j-1]
                // 2. Sabse badi stick ko baaki (i-1) positions me se kisi me rakho -> (i-1) * dp[i-1][j]
                dp[i][j] = (dp[i - 1][j - 1] + (i - 1) * dp[i - 1][j]) % MOD;
            }
        }
        
        return (int) dp[n][k];
    }
}