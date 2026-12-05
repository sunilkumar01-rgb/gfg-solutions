import java.util.Arrays;
import java.util.PriorityQueue;

class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] indexedTasks = new int[n][3];
        for (int i = 0; i < n; i++) {
            indexedTasks[i] = new int[]{tasks[i][0], tasks[i][1], i};
        }
        
        // Sort by enqueue time
        Arrays.sort(indexedTasks, (a, b) -> Integer.compare(a[0], b[0]));
        
        // Min-Heap: {processing_time, index}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> 
            a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1])
        );
        
        int[] ans = new int[n];
        int time = 0, i = 0, ansIdx = 0;
        
        while (i < n || !pq.isEmpty()) {
            if (pq.isEmpty() && time < indexedTasks[i][0]) {
                time = indexedTasks[i][0];
            }
            while (i < n && indexedTasks[i][0] <= time) {
                pq.add(new int[]{indexedTasks[i][1], indexedTasks[i][2]});
                i++;
            }
            
            int[] curr = pq.poll();
            time += curr[0];
            ans[ansIdx++] = curr[1];
        }
        
        return ans;
    }
}