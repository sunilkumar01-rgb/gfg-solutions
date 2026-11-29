class Solution {
    public static boolean matSearch(int mat[][], int x) {
        int n = mat.length;
        int m = mat[0].length;

        int i = 0, j = m - 1; // Top-Right corner se start karo

        while (i < n && j >= 0) {
            if (mat[i][j] == x) {
                return true;
            } else if (mat[i][j] > x) {
                j--; // Left jao (kyunki left me chhote elements hain)
            } else {
                i++; // Neeche jao (kyunki neeche bade elements hain)
            }
        }

        return false;
    }
}