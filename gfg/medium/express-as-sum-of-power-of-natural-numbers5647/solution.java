class Solution {
    static final int MOD = 1000000007;

    public int numOfWays(int n, int x) {
        // dp[i] matlab sum 'i' banane ke total tarike
        long[] dp = new long[n + 1];
        dp[0] = 1; // 0 banane ka 1 tarika (kuch na lena)

        // Har unique natural number ko ek-ek karke check karo
        for (int i = 1; ; i++) {
            long power = 1;
            // i^x calculate karo
            for (int j = 0; j < x; j++) {
                power *= i;
                if (power > n) break;
            }

            // Agar power n se bada ho gaya, toh aage ke numbers ki power aur bhi badi hogi
            if (power > n) break;

            // 0-1 Knapsack logic (Peeche se aage dp update karo taaki ek number ek hi baar use ho)
            for (int sum = n; sum >= power; sum--) {
                dp[sum] = (dp[sum] + dp[(int)(sum - power)]) % MOD;
            }
        }

        return (int) dp[n];
    }
}