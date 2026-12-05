class Solution {
    public void findNextGen(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        // 8 directions (up, down, left, right, diagonals)
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int liveNeighbors = 0;

                // Count live neighbors
                for (int k = 0; k < 8; k++) {
                    int nr = i + dx[k];
                    int nc = j + dy[k];
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n) {
                        // 1 ya -1 dono ka matlab original state me alive tha
                        if (Math.abs(mat[nr][nc]) == 1) {
                            liveNeighbors++;
                        }
                    }
                }

                // Apply rules (In-place update using 2 and -1)
                if (mat[i][j] == 1) {
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        mat[i][j] = -1; // Alive -> Dead
                    }
                } else if (mat[i][j] == 0) {
                    if (liveNeighbors == 3) {
                        mat[i][j] = 2; // Dead -> Alive
                    }
                }
            }
        }

        // Final state update
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == -1) {
                    mat[i][j] = 0;
                } else if (mat[i][j] == 2) {
                    mat[i][j] = 1;
                }
            }
        }
    }
}