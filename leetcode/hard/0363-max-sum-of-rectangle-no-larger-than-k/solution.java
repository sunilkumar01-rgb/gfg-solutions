import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int maxSum = Integer.MIN_VALUE;

        for (int left = 0; left < cols; left++) {
            int[] rowSum = new int[rows];
            for (int right = left; right < cols; right++) {
                for (int r = 0; r < rows; r++) {
                    rowSum[r] += matrix[r][right];
                }

                TreeSet<Integer> set = new TreeSet<>();
                set.add(0);
                int currSum = 0;

                for (int sum : rowSum) {
                    currSum += sum;
                    Integer target = set.ceiling(currSum - k);
                    if (target != null) {
                        maxSum = Math.max(maxSum, currSum - target);
                    }
                    set.add(currSum);
                }
            }
        }
        return maxSum;
    }
}
