class Solution {
    public int kthSmallest(int[][] mat, int k) {
        int n = mat.length;
        int low = mat[0][0], high = mat[n - 1][n - 1];

        // Binary Search on Answer
        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = 0;
            int j = n - 1;

            // Har row me count karo kitne elements mid se chhote/barabar hain
            for (int i = 0; i < n; i++) {
                while (j >= 0 && mat[i][j] > mid) {
                    j--;
                }
                count += (j + 1);
            }

            if (count < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}