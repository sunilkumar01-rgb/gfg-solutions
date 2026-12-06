class Solution {
    public int captureForts(int[] forts) {
        int maxCaptured = 0;
        int n = forts.length;
        
        // Har fort (1 ya -1) se next opposite fort tak distance check karo
        for (int i = 0; i < n; i++) {
            if (forts[i] == 1 || forts[i] == -1) {
                int j = i + 1;
                int count = 0;
                
                // Agle fort tak jao
                while (j < n) {
                    if (forts[j] == forts[i]) break; // Same fort mil gaya, invalid
                    if (forts[j] != 0) {
                        // Opposite fort mil gaya
                        maxCaptured = Math.max(maxCaptured, count);
                        break;
                    }
                    count++;
                    j++;
                }
            }
        }
        return maxCaptured;
    }
}
