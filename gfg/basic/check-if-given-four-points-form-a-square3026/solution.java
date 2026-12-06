import java.util.Arrays;

class Solution {
    static boolean isSquare(int[][] points) {
        // Har point se baaki points ki distances nikaalo
        long[] distances = new long[6];
        int idx = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                long dx = points[i][0] - points[j][0];
                long dy = points[i][1] - points[j][1];
                distances[idx++] = dx * dx + dy * dy;
            }
        }

        // Distances ko sort karo
        Arrays.sort(distances);

        // Square ke liye: 4 sides equal (non-zero) aur 2 diagonals equal
        // d1, d2, d3, d4 sides hain; d5, d6 diagonals
        return distances[0] > 0 && 
               distances[0] == distances[1] && 
               distances[1] == distances[2] && 
               distances[2] == distances[3] && 
               distances[4] == distances[5];
    }
}