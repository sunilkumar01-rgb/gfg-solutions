import java.util.*;

class Solution {
    public int amountOfTime(TreeNode root, int start) {
        HashMap<Integer, List<Integer>> adj = new HashMap<>();
        buildGraph(root, null, adj);
        
        Queue<Integer> q = new LinkedList<>();
        HashSet<Integer> visited = new HashSet<>();
        q.add(start);
        visited.add(start);
        int time = 0;
        
        while (!q.isEmpty()) {
            int size = q.size();
            boolean infected = false;
            for (int i = 0; i < size; i++) {
                int curr = q.poll();
                for (int neighbor : adj.getOrDefault(curr, new ArrayList<>())) {
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        q.add(neighbor);
                        infected = true;
                    }
                }
            }
            if (infected) time++;
        }
        return time;
    }
    
    private void buildGraph(TreeNode node, TreeNode parent, HashMap<Integer, List<Integer>> adj) {
        if (node == null) return;
        
        if (parent != null) {
            adj.putIfAbsent(node.val, new ArrayList<>());
            adj.putIfAbsent(parent.val, new ArrayList<>());
            adj.get(node.val).add(parent.val);
            adj.get(parent.val).add(node.val);
        }
        
        buildGraph(node.left, node, adj);
        buildGraph(node.right, node, adj);
    }
}