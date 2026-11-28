import java.util.ArrayList;

class Solution {
    static ArrayList<Integer> diagView(int mat[][]) {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = mat.length;

        // Upper triangle (including main diagonal)
        for (int col = 0; col < n; col++) {
            int i = 0, j = col;
            while (i < n && j >= 0) {
                ans.add(mat[i][j]);
                i++;
                j--;
            }
        }

        // Lower triangle
        for (int row = 1; row < n; row++) {
            int i = row, j = n - 1;
            while (i < n && j >= 0) {
                ans.add(mat[i][j]);
                i++;
                j--;
            }
        }

        return ans;
    }
}