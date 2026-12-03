import java.util.Arrays;
import java.util.HashMap;

class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[2];
        int val;
    }
    
    public int[] maximizeXor(int[] nums, int[][] queries) {
        Arrays.sort(nums);
        int n = queries.length;
        int[] ans = new int[n];
        
        // Queries ko mi ke hisaab se sort karo (index ke saath)
        int[][] q = new int[n][3];
        for (int i = 0; i < n; i++) {
            q[i][0] = queries[i][0]; // xi
            q[i][1] = queries[i][1]; // mi
            q[i][2] = i; // original index
        }
        Arrays.sort(q, (a, b) -> a[1] - b[1]);
        
        TrieNode root = new TrieNode();
        int j = 0;
        
        for (int i = 0; i < n; i++) {
            int xi = q[i][0], mi = q[i][1], idx = q[i][2];
            
            // Jo numbers mi se chhote hain unhe Trie me insert karo
            while (j < nums.length && nums[j] <= mi) {
                insert(root, nums[j]);
                j++;
            }
            
            if (j == 0) ans[idx] = -1; // Koi number mila hi nahi
            else ans[idx] = getMaxXor(root, xi);
        }
        
        return ans;
    }
    
    private void insert(TrieNode root, int num) {
        TrieNode curr = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (curr.children[bit] == null) curr.children[bit] = new TrieNode();
            curr = curr.children[bit];
        }
        curr.val = num;
    }
    
    private int getMaxXor(TrieNode root, int num) {
        TrieNode curr = root;
        for (int i = 31; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (curr.children[1 - bit] != null) curr = curr.children[1 - bit];
            else curr = curr.children[bit];
        }
        return num ^ curr.val;
    }
}