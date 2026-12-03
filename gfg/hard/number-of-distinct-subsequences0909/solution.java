import java.util.Arrays;

class Solution {
    int distinctSubseq(String str) {
        int n = str.length();
        long MOD = 1000000007;
        long[] dp = new long[n + 1];
        dp[0] = 1; // Empty subsequence count hota hai

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for (int i = 1; i <= n; i++) {
            dp[i] = (2 * dp[i - 1]) % MOD;

            int ch = str.charAt(i - 1) - 'a';

            // Agar character pehle aa chuka hai, toh uske duplicate subsequences hatao
            if (last[ch] != -1) {
                dp[i] = (dp[i] - dp[last[ch]]) % MOD;
                if (dp[i] < 0) dp[i] += MOD;
            }

            last[ch] = i - 1;
        }

        // Is question me empty subsequence bhi count hota hai, isliye -1 nahi karenge
        return (int) dp[n];
    }
}