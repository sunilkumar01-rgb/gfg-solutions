import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public int minRefuelStops(int target, int startFuel, int[][] stations) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int n = stations.length;
        int stops = 0;
        int i = 0;
        long maxReach = startFuel;
        
        while (maxReach < target) {
            // Jo stations current reach me aa gaye hain, unka fuel heap me daalo
            while (i < n && stations[i][0] <= maxReach) {
                maxHeap.offer(stations[i][1]);
                i++;
            }
            
            // Agar heap khali hai, matlab aage nahi ja sakte
            if (maxHeap.isEmpty()) {
                return -1;
            }
            
            // Sabse zyada fuel wale station se refuel karo
            maxReach += maxHeap.poll();
            stops++;
        }
        
        return stops;
    }
}