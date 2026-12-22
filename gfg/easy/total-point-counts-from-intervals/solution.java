class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // Difference array of size n + 1 to safely mark (r + 1)
        int[] diff = new int[n + 1];

        // 1. Apply each range update in O(1) time
        for (int[] interval : intervals) {
            int l = interval[0];
            int r = interval[1];
            int count = interval[2];

            diff[l] += count;
            diff[r + 1] -= count;
        }

        // 2. Compute prefix sums to get the final count at every point
        int[] result = new int[n];
        int runningSum = 0;

        for (int i = 0; i < n; i++) {
            runningSum += diff[i];
            result[i] = runningSum;
        }

        return result;
    }
}
