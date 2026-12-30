import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> matrixDiagonally(int[][] mat) {
        int n = mat.length;
        List<Integer> ans = new ArrayList<>(n * n);

        for (int d = 0; d <= 2 * (n - 1); d++) {
            int startRow = Math.max(0, d - (n - 1));
            int endRow = Math.min(n - 1, d);

            if (d % 2 == 1) {
                // Up-right se down-left
                for (int i = startRow; i <= endRow; i++) {
                    ans.add(mat[i][d - i]);
                }
            } else {
                // Down-left se up-right
                for (int i = endRow; i >= startRow; i--) {
                    ans.add(mat[i][d - i]);
                }
            }
        }
        return ans;
    }
}
