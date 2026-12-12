class Solution {
    static boolean equalPartition(int arr[]) {
        int n = arr.length;
        int sum = 0;

        // Total sum calculate karo
        for (int num : arr) {
            sum += num;
        }

        // Agar total sum odd hai, toh equal partition possible nahi hai
        if (sum % 2 != 0) {
            return false;
        }

        int target = sum / 2;

        // dp[i] matlab: kya sum 'i' banana possible hai?
        boolean[] dp = new boolean[target + 1];
        dp[0] = true; // Sum 0 hamesha possible hai (kuch na lo)

        for (int num : arr) {
            // Peeche se aage update karo (0-1 Knapsack logic)
            for (int j = target; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
        }

        return dp[target];
    }
}