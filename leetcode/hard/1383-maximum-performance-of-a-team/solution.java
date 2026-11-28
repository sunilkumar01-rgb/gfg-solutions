import java.util.*;

class Solution {
    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] engineers = new int[n][2];
        for (int i = 0; i < n; i++) {
            engineers[i] = new int[]{efficiency[i], speed[i]};
        }
        
        // Efficiency ke descending order me sort karo
        Arrays.sort(engineers, (a, b) -> b[0] - a[0]);
        
        // Min-heap me speeds store karenge
        PriorityQueue<Integer> pq = new PriorityQueue<>(k, (a, b) -> a - b);
        long teamSpeed = 0;
        long maxPerf = 0;
        long MOD = 1000000007;
        
        for (int[] eng : engineers) {
            int eff = eng[0];
            int spd = eng[1];
            
            // Agar team size k se bada ho jaye, toh sabse slow engineer ko hatao
            if (pq.size() == k) {
                teamSpeed -= pq.poll();
            }
            pq.add(spd);
            teamSpeed += spd;
            
            maxPerf = Math.max(maxPerf, teamSpeed * eff);
        }
        
        return (int) (maxPerf % MOD);
    }
}