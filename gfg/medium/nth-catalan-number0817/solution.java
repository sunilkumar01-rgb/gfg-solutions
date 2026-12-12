class Solution {
    public static int findCatalan(int n) {
        // dp[i] store karega i-th Catalan number
        // Constraints n <= 19 hain, isliye answer int ki limit (2^31 - 1) me fit ho jayega.
        int[] dp = new int[n + 1];
        dp[0] = 1; // Base case
        if (n > 0) dp[1] = 1;

        // Recursive formula: C(n) = sum( C(i) * C(n-1-i) ) for i = 0 to n-1
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
            }
        }

        return dp[n];
    }
}