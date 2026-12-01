class Solution {
    public String getDirections(TreeNode root, int startValue, int destValue) {
        StringBuilder startPath = new StringBuilder();
        StringBuilder destPath = new StringBuilder();
        
        findPath(root, startValue, startPath);
        findPath(root, destValue, destPath);
        
        // Remove common prefix (LCA tak ka path)
        int i = 0, j = 0;
        while (i < startPath.length() && j < destPath.length() && startPath.charAt(i) == destPath.charAt(j)) {
            i++; j++;
        }
        
        StringBuilder ans = new StringBuilder();
        for (int k = i; k < startPath.length(); k++) {
            ans.append('U');
        }
        ans.append(destPath.substring(j));
        
        return ans.toString();
    }
    
    private boolean findPath(TreeNode root, int target, StringBuilder path) {
        if (root == null) return false;
        if (root.val == target) return true;
        
        path.append('L');
        if (findPath(root.left, target, path)) return true;
        path.deleteCharAt(path.length() - 1);
        
        path.append('R');
        if (findPath(root.right, target, path)) return true;
        path.deleteCharAt(path.length() - 1);
        
        return false;
    }
}