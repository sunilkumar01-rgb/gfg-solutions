import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> solveQueries(int n, int m, int[][] queries) {
        int[] rowMap = new int[n];
        int[] colMap = new int[m];

        for (int i = 0; i < n; i++) rowMap[i] = i;
        for (int j = 0; j < m; j++) colMap[j] = j;

        ArrayList<Integer> ans = new ArrayList<>();

        for (int[] q : queries) {
            int type = q[0];
            int a = q[1];
            int b = q[2];

            if (type == 1) {
                int temp = rowMap[a];
                rowMap[a] = rowMap[b];
                rowMap[b] = temp;
            } else if (type == 2) {
                int temp = colMap[a];
                colMap[a] = colMap[b];
                colMap[b] = temp;
            } else {
                int origR = rowMap[a];
                int origC = colMap[b];
                ans.add(origR * m + origC + 1);
            }
        }

        return ans;
    }
}
