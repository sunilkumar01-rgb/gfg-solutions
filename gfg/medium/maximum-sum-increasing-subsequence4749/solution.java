class Solution {
    public int maxSumIS(int arr[]) {
        int n = arr.length;
        if (n == 0) return 0;

        // dp[i] = maximum sum of increasing subsequence ending at index i
        int[] dp = new int[n];
        int maxSum = 0;

        for (int i = 0; i < n; i++) {
            dp[i] = arr[i]; // Khud ka sum

            // Pichle saare elements check karo
            for (int j = 0; j < i; j++) {
                // Agar current element pichle se bada hai (strictly increasing)
                if (arr[i] > arr[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + arr[i]);
                }
            }
            // Overall maximum sum track karo
            maxSum = Math.max(maxSum, dp[i]);
        }

        return maxSum;
    }
}