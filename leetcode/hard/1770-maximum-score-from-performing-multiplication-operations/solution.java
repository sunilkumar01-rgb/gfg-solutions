class Solution {
    public int maximumScore(int[] nums, int[] multipliers) {
        int n = nums.length;
        int m = multipliers.length;
        
        // dp[i][j] matlab: humne left se 'i' numbers liye hain aur total 'j' operations ho chuke hain
        // Isliye right se (j - i) numbers liye honge.
        int[][] dp = new int[m + 1][m + 1];
        
        // Peeche se aage (bottom-up DP) calculate karo
        for (int i = m - 1; i >= 0; i--) {
            for (int left = i; left >= 0; left--) {
                int right = n - 1 - (i - left);
                
                // Left se number uthao
                int takeLeft = nums[left] * multipliers[i] + dp[i + 1][left + 1];
                
                // Right se number uthao
                int takeRight = nums[right] * multipliers[i] + dp[i + 1][left];
                
                dp[i][left] = Math.max(takeLeft, takeRight);
            }
        }
        
        return dp[0][0];
    }
}