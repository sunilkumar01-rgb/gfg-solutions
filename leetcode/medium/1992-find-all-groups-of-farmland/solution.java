import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r1 = 0; r1 < m; r1++) {
            for (int c1 = 0; c1 < n; c1++) {
                // Found the top-left corner of a new farmland rectangle
                if (land[r1][c1] == 1) {
                    int r2 = r1;
                    int c2 = c1;

                    // Expand downward to find the bottom edge
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    // Expand rightward to find the right edge
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark the entire rectangle as visited (0) so we don't recount it
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    // Store [top-left row, top-left col, bottom-right row, bottom-right col]
                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        // Convert List<int[]> to int[][]
        return result.toArray(new int[result.size()][]);
    }
}
