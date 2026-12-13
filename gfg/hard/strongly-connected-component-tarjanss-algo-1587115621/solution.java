import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Finish time ke hisaab se nodes ko stack me push karo
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Graph ko reverse karo
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i < V; i++) revAdj.add(new ArrayList<>());

        for (int i = 0; i < V; i++) {
            for (int neighbor : adj.get(i)) {
                revAdj.get(neighbor).add(i);
            }
        }

        // Step 3: Stack se nodes nikaal kar reversed graph par DFS chalao
        Arrays.fill(visited, false);
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                ArrayList<Integer> scc = new ArrayList<>();
                dfs2(node, revAdj, visited, scc);
                Collections.sort(scc); // Current SCC ke vertices sort karo
                ans.add(scc);
            }
        }

        // Step 4: Saare SCCs ko lexicographical order me sort karo
        Collections.sort(ans, (a, b) -> {
            for (int i = 0; i < Math.min(a.size(), b.size()); i++) {
                if (!a.get(i).equals(b.get(i))) {
                    return a.get(i) - b.get(i);
                }
            }
            return a.size() - b.size();
        });

        return ans;
    }

    private void dfs1(int node, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[node] = true;
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) dfs1(neighbor, adj, visited, stack);
        }
        stack.push(node);
    }

    private void dfs2(int node, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited, ArrayList<Integer> scc) {
        visited[node] = true;
        scc.add(node); // Node ko current SCC list me add karo
        for (int neighbor : revAdj.get(node)) {
            if (!visited[neighbor]) dfs2(neighbor, revAdj, visited, scc);
        }
    }
}