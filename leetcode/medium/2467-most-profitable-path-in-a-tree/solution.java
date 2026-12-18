import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    List<Integer>[] adj;
    int[] bobTime;
    
    public int mostProfitablePath(int[][] edges, int bob, int[] amount) {
        int n = amount.length;
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) adj[i] = new ArrayList<>();
        
        for (int[] e : edges) {
            adj[e[0]].add(e[1]);
            adj[e[1]].add(e[0]);
        }
        
        // Bob ke har node par pahunchne ka time store karo
        bobTime = new int[n];
        Arrays.fill(bobTime, Integer.MAX_VALUE);
        findBobPath(bob, -1, 0);
        
        return dfsAlice(0, -1, 0, 0, amount);
    }
    
    private boolean findBobPath(int u, int parent, int time) {
        bobTime[u] = time;
        if (u == 0) return true;
        
        for (int v : adj[u]) {
            if (v != parent) {
                if (findBobPath(v, u, time + 1)) return true;
            }
        }
        bobTime[u] = Integer.MAX_VALUE; // Ye node Bob ke path me nahi hai
        return false;
    }
    
    private int dfsAlice(int u, int parent, int time, int currIncome, int[] amount) {
        int income = currIncome;
        
        if (time < bobTime[u]) {
            income += amount[u]; // Alice pehle pahunchi
        } else if (time == bobTime[u]) {
            income += amount[u] / 2; // Dono same time par
        }
        // Agar time > bobTime[u], toh Bob pehle aaya, Alice ko 0 milta hai
        
        // Leaf node check (root 0 ko leaf nahi maanna)
        if (adj[u].size() == 1 && u != 0) {
            return income;
        }
        
        int maxIncome = Integer.MIN_VALUE;
        for (int v : adj[u]) {
            if (v != parent) {
                maxIncome = Math.max(maxIncome, dfsAlice(v, u, time + 1, income, amount));
            }
        }
        return maxIncome;
    }
}