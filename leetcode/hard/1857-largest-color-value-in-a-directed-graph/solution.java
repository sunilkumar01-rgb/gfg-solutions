import java.util.*;

class Solution {
    public int largestPathValue(String colors, int[][] edges) {
        int n = colors.length();
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        
        int[] indegree = new int[n];
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            indegree[edge[1]]++;
        }
        
        // dp[node][color] = max count of color in path ending at node
        int[][] dp = new int[n][26];
        Queue<Integer> q = new LinkedList<>();
        
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) q.add(i);
            dp[i][colors.charAt(i) - 'a'] = 1;
        }
        
        int visited = 0;
        int ans = 0;
        
        while (!q.isEmpty()) {
            int u = q.poll();
            visited++;
            ans = Math.max(ans, dp[u][colors.charAt(u) - 'a']);
            
            for (int v : adj.get(u)) {
                for (int c = 0; c < 26; c++) {
                    int add = (colors.charAt(v) - 'a' == c) ? 1 : 0;
                    dp[v][c] = Math.max(dp[v][c], dp[u][c] + add);
                }
                indegree[v]--;
                if (indegree[v] == 0) q.add(v);
            }
        }
        
        return visited == n ? ans : -1;
    }
}