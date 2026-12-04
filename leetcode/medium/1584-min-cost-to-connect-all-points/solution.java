import java.util.PriorityQueue;

class Solution {
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean[] visited = new boolean[n];
        // Min-Heap: {cost, point_index}
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0});
        
        int minCost = 0;
        int edgesAdded = 0;
        
        while (edgesAdded < n) {
            int[] curr = pq.poll();
            int cost = curr[0];
            int i = curr[1];
            
            if (visited[i]) continue;
            
            visited[i] = true;
            minCost += cost;
            edgesAdded++;
            
            // Baaki saare unvisited points ki distance calculate karo
            for (int j = 0; j < n; j++) {
                if (!visited[j]) {
                    int dist = Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
                    pq.add(new int[]{dist, j});
                }
            }
        }
        
        return minCost;
    }
}