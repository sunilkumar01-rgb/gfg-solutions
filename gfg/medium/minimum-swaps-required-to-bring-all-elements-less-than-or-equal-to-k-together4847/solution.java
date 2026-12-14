class Solution {
    int minSwap(int[] arr, int k) {
        int n = arr.length;

        // 1. Count total elements <= k (this is our fixed window size)
        int good = 0;
        for (int num : arr) {
            if (num <= k) {
                good++;
            }
        }

        // Edge case: 0 or all elements are <= k, so 0 swaps needed
        if (good <= 1 || good == n) {
            return 0;
        }

        // 2. Count elements > k ("bad" elements) in the first window of size 'good'
        int bad = 0;
        for (int i = 0; i < good; i++) {
            if (arr[i] > k) {
                bad++;
            }
        }

        int minSwaps = bad;

        // 3. Slide the window from index 1 to n - good
        for (int i = 0, j = good; j < n; i++, j++) {
            // Remove the outgoing element on the left
            if (arr[i] > k) {
                bad--;
            }
            // Add the incoming element on the right
            if (arr[j] > k) {
                bad++;
            }
            // Update the minimum swaps required
            minSwaps = Math.min(minSwaps, bad);
        }

        return minSwaps;
    }
}
