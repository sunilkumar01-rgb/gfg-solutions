class Solution {
    static int kthAncestor(Node root, int k, int node) {
        // Path find karo root se target node tak
        java.util.ArrayList<Integer> path = new java.util.ArrayList<>();
        if (!findPath(root, node, path)) {
            return -1;
        }

        // Path ka size check karo (kitne ancestors hain)
        // Agar path size <= k hai, matlab k-th ancestor exist nahi karta
        if (path.size() <= k) {
            return -1;
        }

        // k-th ancestor path ke (size - 1 - k) index par hoga
        return path.get(path.size() - 1 - k);
    }

    private static boolean findPath(Node root, int target, java.util.ArrayList<Integer> path) {
        if (root == null) return false;

        path.add(root.data); // Current node ko path me daalo

        if (root.data == target) return true;

        // Left ya Right me target dhundho
        if (findPath(root.left, target, path) || findPath(root.right, target, path)) {
            return true;
        }

        // Agar target nahi mila, toh path se hatao (backtrack)
        path.remove(path.size() - 1);
        return false;
    }
}