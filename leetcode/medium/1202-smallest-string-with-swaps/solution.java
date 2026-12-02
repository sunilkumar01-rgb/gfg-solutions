import java.util.*;

class Solution {
    int[] parent;
    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        
        // Pairs ko union karo
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        
        // Har component ke liye characters collect karo
        HashMap<Integer, List<Character>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }
        
        // Har component ke characters ko sort karo
        for (List<Character> list : map.values()) {
            Collections.sort(list);
        }
        
        // Reconstruct string
        char[] ans = new char[n];
        HashMap<Integer, Integer> indexMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            int idx = indexMap.getOrDefault(root, 0);
            ans[i] = map.get(root).get(idx);
            indexMap.put(root, idx + 1);
        }
        
        return new String(ans);
    }
    
    private int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
    
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}