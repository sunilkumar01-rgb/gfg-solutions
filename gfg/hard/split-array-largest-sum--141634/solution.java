class Solution {
    public int splitArray(int[] arr, int k) {
        int n = arr.length;
        if (k > n) return -1; // Agar parts array size se bade hain

        long low = 0, high = 0;
        for (int num : arr) {
            low = Math.max(low, num); // Min possible max sum (single largest element)
            high += num;              // Max possible max sum (sum of all elements)
        }

        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;

            if (isPossible(arr, k, mid)) {
                ans = mid;
                high = mid - 1; // Try to minimize further
            } else {
                low = mid + 1;  // Need bigger max sum
            }
        }

        return (int) ans;
    }

    private boolean isPossible(int[] arr, int k, long maxSum) {
        int parts = 1;
        long currentSum = 0;

        for (int num : arr) {
            currentSum += num;
            if (currentSum > maxSum) {
                parts++;
                currentSum = num;
                if (parts > k) return false;
            }
        }
        return true;
    }
}