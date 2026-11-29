import java.util.*;

class Solution {
    int count = 0;
    
    public int minReorder(int n, int[][] connections) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        for (int[] conn : connections) {
            adj.get(conn[0]).add(new int[]{conn[1], 1}); // Forward edge (needs reversal)
            adj.get(conn[1]).add(new int[]{conn[0], 0}); // Backward edge
        }
        
        boolean[] visited = new boolean[n];
        dfs(0, adj, visited);
        return count;
    }
    
    private void dfs(int node, ArrayList<ArrayList<int[]>> adj, boolean[] visited) {
        visited[node] = true;
        for (int[] neighbor : adj.get(node)) {
            if (!visited[neighbor[0]]) {
                if (neighbor[1] == 1) count++; // Agar edge city se bahar jaa raha hai
                dfs(neighbor[0], adj, visited);
            }
        }
    }
}