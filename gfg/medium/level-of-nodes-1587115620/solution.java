import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        int V = adj.size();

        // Edge case: starting vertex 0 is always at level 0
        if (x == 0) {
            return 0;
        }

        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();

        // Start BFS from vertex 0
        queue.offer(0);
        visited[0] = true;
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            // Process all nodes at the current level
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();

                if (curr == x) {
                    return level;
                }

                // Visit all unvisited adjacent nodes
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }

            // Move to the next level
            level++;
        }

        // Vertex x is not reachable from vertex 0
        return -1;
    }
}
