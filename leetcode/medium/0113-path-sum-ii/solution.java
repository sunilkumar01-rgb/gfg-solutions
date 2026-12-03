import java.util.*;

class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(root, targetSum, new ArrayList<>(), ans);
        return ans;
    }
    
    private void backtrack(TreeNode node, int sum, List<Integer> curr, List<List<Integer>> ans) {
        if (node == null) return;
        curr.add(node.val);
        
        if (node.left == null && node.right == null && sum == node.val) {
            ans.add(new ArrayList<>(curr));
        } else {
            backtrack(node.left, sum - node.val, curr, ans);
            backtrack(node.right, sum - node.val, curr, ans);
        }
        curr.remove(curr.size() - 1);
    }
}