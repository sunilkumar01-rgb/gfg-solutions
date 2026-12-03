class Solution {
    public int palPartition(String s) {
        int n = s.length();
        if (n == 0) return 0;

        // dp[i] = minimum cuts needed for substring s[0...i]
        int[] dp = new int[n];
        // isPal[i][j] = true agar s[i...j] palindrome hai
        boolean[][] isPal = new boolean[n][n];

        for (int i = 0; i < n; i++) {
            dp[i] = i; // Worst case: har character ko alag karna pade (i cuts)

            for (int j = 0; j <= i; j++) {
                // Check if s[j...i] is palindrome
                if (s.charAt(i) == s.charAt(j) && (i - j <= 2 || isPal[j + 1][i - 1])) {
                    isPal[j][i] = true;

                    if (j == 0) {
                        dp[i] = 0; // Poora s[0...i] palindrome hai, koi cut nahi chahiye
                    } else {
                        // Cut lagao s[j-1] ke baad
                        dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                    }
                }
            }
        }

        return dp[n - 1];
    }
}