class Solution {
    public int celebrity(int mat[][]) {
        int n = mat.length;
        int candidate = 0;

        // Step 1: Ek potential candidate dhundho (2 pointer approach)
        for (int i = 1; i < n; i++) {
            if (mat[candidate][i] == 1) {
                candidate = i;
            }
        }

        // Step 2: Verify karo ki wo sach me celebrity hai ya nahi
        for (int i = 0; i < n; i++) {
            if (i != candidate) {
                // Agar candidate kisi ko jaanta hai YA koi candidate ko nahi jaanta
                if (mat[candidate][i] == 1 || mat[i][candidate] == 0) {
                    return -1;
                }
            }
        }

        return candidate;
    }
}