import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public ArrayList<Integer> shortestPath(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                           int src, int dest) {
        int V = adj.size(); // 1-based vertices from 1 to V

        // 1. Run Dijkstra starting from 'dest' to get shortest distance from every node to 'dest'
        long[] dist = new long[V + 1];
        long INF = Long.MAX_VALUE / 4;
        Arrays.fill(dist, INF);
        dist[dest] = 0;

        // Min-Heap storing long[]{distance, vertex}
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];

            if (d > dist[u]) {
                continue;
            }

            // adj is 0-indexed in ArrayList, so vertex 'u' is at index (u - 1)
            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        // 2. If 'src' cannot reach 'dest', return [-1]
        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] >= INF) {
            path.add(-1);
            return path;
        }

        // 3. Reconstruct the lexicographically smallest shortest path from 'src' to 'dest'
        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int bestNext = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(curr - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Check if edge (curr -> v) lies on an optimal shortest path to 'dest'
                if (w + dist[v] == dist[curr]) {
                    if (v < bestNext) {
                        bestNext = v;
                    }
                }
            }

            curr = bestNext;
            path.add(curr);
        }

        return path;
    }
}
