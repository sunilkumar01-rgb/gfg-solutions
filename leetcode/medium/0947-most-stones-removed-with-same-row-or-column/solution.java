import java.util.HashMap;
import java.util.Map;

class Solution {
    public int removeStones(int[][] stones) {
        int n = stones.length;
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        
        int count = n; // Initially sab alag components hain
        
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                // Agar same row ya same col me hain, toh union karo
                if (stones[i][0] == stones[j][0] || stones[i][1] == stones[j][1]) {
                    int rootI = find(parent, i);
                    int rootJ = find(parent, j);
                    if (rootI != rootJ) {
                        parent[rootI] = rootJ;
                        count--; // Ek component kam ho gaya
                    }
                }
            }
        }
        
        // Total stones - connected components = max stones removed
        return n - count;
    }
    
    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}