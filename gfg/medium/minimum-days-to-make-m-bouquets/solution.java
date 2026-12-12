class Solution {
    public int minDaysBloom(int[] arr, int k, int m) {
        int n = arr.length;

        // Agar total flowers se zyada chahiye, toh possible nahi hai
        if ((long) m * k > n) {
            return -1;
        }

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Min aur max bloom days nikaalo (Binary Search ka range)
        for (int day : arr) {
            low = Math.min(low, day);
            high = Math.max(high, day);
        }

        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(arr, k, m, mid)) {
                ans = mid;
                high = mid - 1; // Try to find smaller day
            } else {
                low = mid + 1; // Need more days
            }
        }

        return ans;
    }

    private boolean isPossible(int[] arr, int k, int m, int day) {
        int bouquets = 0;
        int adjacentFlowers = 0;

        for (int bloomDay : arr) {
            if (bloomDay <= day) {
                adjacentFlowers++;
                // Agar k adjacent flowers mil gaye, toh 1 bouquet ban gaya
                if (adjacentFlowers == k) {
                    bouquets++;
                    adjacentFlowers = 0;
                }
            } else {
                // Agar bloom nahi hua, toh sequence break ho gaya
                adjacentFlowers = 0;
            }
        }

        return bouquets >= m;
    }
}