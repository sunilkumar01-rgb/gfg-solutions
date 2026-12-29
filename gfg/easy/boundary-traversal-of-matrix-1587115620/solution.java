import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> boundaryTraversal(int mat[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = mat.length;
        int m = mat[0].length;

        // Edge Case 1: Sirf ek row ho
        if (n == 1) {
            for (int j = 0; j < m; j++) {
                ans.add(mat[0][j]);
            }
            return ans;
        }

        // Edge Case 2: Sirf ek column ho
        if (m == 1) {
            for (int i = 0; i < n; i++) {
                ans.add(mat[i][0]);
            }
            return ans;
        }

        // 1. Top row (left se right)
        for (int j = 0; j < m; j++) {
            ans.add(mat[0][j]);
        }

        // 2. Right column (top+1 se bottom)
        for (int i = 1; i < n; i++) {
            ans.add(mat[i][m - 1]);
        }

        // 3. Bottom row (right-1 se left)
        for (int j = m - 2; j >= 0; j--) {
            ans.add(mat[n - 1][j]);
        }

        // 4. Left column (bottom-1 se top+1)
        for (int i = n - 2; i >= 1; i--) {
            ans.add(mat[i][0]);
        }

        return ans;
    }
}
