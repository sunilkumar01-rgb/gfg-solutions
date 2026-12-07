class Solution {
    public int median(int[][] mat) {
        int r = mat.length;
        int c = mat[0].length;

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;

        // Matrix ka sabse chhota aur sabse bada element dhundho
        for (int i = 0; i < r; i++) {
            low = Math.min(low, mat[i][0]);
            high = Math.max(high, mat[i][c - 1]);
        }

        // Median ki required position (0-based indexing)
        int required = (r * c) / 2;

        // Binary Search on Answer
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int count = 0;

            // Har row me count karo kitne elements mid se chhote ya barabar hain
            for (int i = 0; i < r; i++) {
                count += countLessThanOrEqual(mat[i], mid);
            }

            // Agar count required se kam ya barabar hai, toh median mid se bada hoga
            if (count <= required) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    private int countLessThanOrEqual(int[] row, int target) {
        int left = 0, right = row.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (row[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left; // Total elements jo target se chhote ya barabar hain
    }
}