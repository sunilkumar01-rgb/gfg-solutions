import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

class Solution {
    int reachableRooms(int n, int gates[][]) {
        // Build original graph (adj) and reversed graph (revAdj) for 1-indexed rooms
        List<List<Integer>> adj = new ArrayList<>(n + 1);
        List<List<Integer>> revAdj = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            revAdj.add(new ArrayList<>());
        }

        for (int[] gate : gates) {
            int u = gate[0];
            int v = gate[1];
            adj.get(u).add(v);
            revAdj.get(v).add(u);
        }

        // Step 1: Perform DFS on original graph to record finishing order in a stack
        boolean[] visited = new boolean[n + 1];
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Process nodes in reverse finishing order on the transposed graph to find SCCs
        int[] sccId = new int[n + 1];
        Arrays.fill(sccId, -1);
        List<Integer> sccSizes = new ArrayList<>();
        int sccCount = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (sccId[node] == -1) {
                int size = dfs2(node, revAdj, sccId, sccCount);
                sccSizes.add(size);
                sccCount++;
            }
        }

        // Step 3: Calculate outdegree of each SCC in the condensed DAG
        int[] outdegree = new int[sccCount];
        for (int u = 1; u <= n; u++) {
            for (int v : adj.get(u)) {
                if (sccId[u] != sccId[v]) {
                    outdegree[sccId[u]]++;
                }
            }
        }

        // Step 4: Count sink SCCs (outdegree == 0)
        int sinkCount = 0;
        int answer = 0;
        for (int i = 0; i < sccCount; i++) {
            if (outdegree[i] == 0) {
                sinkCount++;
                answer = sccSizes.get(i);
            }
        }

        // Only if there is strictly ONE sink SCC can all rooms reach it
        return (sinkCount == 1) ? answer : 0;
    }

    private void dfs1(int u, List<List<Integer>> adj, boolean[] visited, Deque<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private int dfs2(int u, List<List<Integer>> revAdj, int[] sccId, int id) {
        sccId[u] = id;
        int size = 1;
        for (int v : revAdj.get(u)) {
            if (sccId[v] == -1) {
                size += dfs2(v, revAdj, sccId, id);
            }
        }
        return size;
    }
}
