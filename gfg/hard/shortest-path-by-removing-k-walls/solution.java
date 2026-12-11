import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int shortestPath(int k, int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;

        // Agar start hi destination hai
        if (n == 1 && m == 1) return 0;

        // Queue store karegi: {row, col, remaining_k, distance}
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{0, 0, k, 0});

        // Visited array: 3D array jisme track hoga ki kis cell par kitne k bache hue ke saath pahunche
        boolean[][][] visited = new boolean[n][m][k + 1];
        visited[0][0][k] = true;

        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1], remK = curr[2], dist = curr[3];

            // 4 directions me move karo
            for (int i = 0; i < 4; i++) {
                int nr = r + dx[i];
                int nc = c + dy[i];

                // Boundary check
                if (nr >= 0 && nr < n && nc >= 0 && nc < m) {
                    // Agar wall hai aur k bacha nahi hai
                    if (mat[nr][nc] == 1 && remK == 0) continue;

                    // Naya k calculate karo
                    int nextK = remK - (mat[nr][nc] == 1 ? 1 : 0);

                    // Agar is state par pehle nahi aaye hain
                    if (!visited[nr][nc][nextK]) {
                        // Destination par pahunch gaye
                        if (nr == n - 1 && nc == m - 1) {
                            return dist + 1;
                        }

                        visited[nr][nc][nextK] = true;
                        q.add(new int[]{nr, nc, nextK, dist + 1});
                    }
                }
            }
        }

        return -1;
    }
}