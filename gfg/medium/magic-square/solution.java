class Solution {
    public boolean magicSquare(int[][] mat) {
        int n = mat.length;
        long maxVal = (long) n * n;
        boolean[] seen = new boolean[n * n + 1];

        // 1. Check karein ki 1 se n^2 tak saare elements distinct aur present hain
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int val = mat[i][j];
                if (val < 1 || val > maxVal || seen[val]) {
                    return false;
                }
                seen[val] = true;
            }
        }

        // 2. Pehli row ka sum targetSum set karein
        long targetSum = 0;
        for (int j = 0; j < n; j++) {
            targetSum += mat[0][j];
        }

        // 3. Saari rows aur columns ka sum check karein
        for (int i = 0; i < n; i++) {
            long rowSum = 0;
            long colSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += mat[i][j];
                colSum += mat[j][i];
            }
            if (rowSum != targetSum || colSum != targetSum) {
                return false;
            }
        }

        // 4. Dono diagonals ka sum check karein
        long diag1 = 0, diag2 = 0;
        for (int i = 0; i < n; i++) {
            diag1 += mat[i][i];
            diag2 += mat[i][n - 1 - i];
        }

        return diag1 == targetSum && diag2 == targetSum;
    }
}
