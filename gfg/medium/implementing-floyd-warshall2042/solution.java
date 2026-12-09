class Solution {
    public void floydWarshall(int[][] dist) {
        int n = dist.length;

        // Floyd Warshall Logic: Har node k ko intermediate banao
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Agar current path infinity nahi hai aur naya path chhota hai
                    if (dist[i][k] != 100000000 && dist[k][j] != 100000000) {
                        dist[i][j] = Math.min(dist[i][j], dist[i][k] + dist[k][j]);
                    }
                }
            }
        }
    }
}