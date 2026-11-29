import java.util.*;

class Solution {
    int timer = 1;

    public ArrayList<ArrayList<Integer>> findBridges(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();
        boolean[] visited = new boolean[n];
        int[] tin = new int[n];
        int[] low = new int[n];
        ArrayList<ArrayList<Integer>> bridges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, -1, adj, visited, tin, low, bridges);
            }
        }
        return bridges;
    }

    private void dfs(int node, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited, int[] tin, int[] low, ArrayList<ArrayList<Integer>> bridges) {
        visited[node] = true;
        tin[node] = low[node] = timer++;

        for (int neighbor : adj.get(node)) {
            if (neighbor == parent) continue;

            if (!visited[neighbor]) {
                dfs(neighbor, node, adj, visited, tin, low, bridges);
                low[node] = Math.min(low[node], low[neighbor]);

                // Agar bridge hai
                if (low[neighbor] > tin[node]) {
                    ArrayList<Integer> bridge = new ArrayList<>();
                    bridge.add(node);
                    bridge.add(neighbor);
                    bridges.add(bridge);
                }
            } else {
                low[node] = Math.min(low[node], tin[neighbor]);
            }
        }
    }
}