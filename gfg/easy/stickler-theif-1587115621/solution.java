class Solution {
    public int findMaxSum(int arr[]) {
        int n = arr.length;
        if (n == 0) return 0;
        if (n == 1) return arr[0];

        // Bottom-up DP (Space Optimized)
        int prev2 = arr[0];
        int prev1 = Math.max(arr[0], arr[1]);

        for (int i = 2; i < n; i++) {
            // Ya toh pichle ghar tak ka max le lo (prev1) 
            // Ya pichle-pichle (prev2) + current ghar (arr[i])
            int current = Math.max(prev1, prev2 + arr[i]);
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
}