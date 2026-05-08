public class InvertBinaryTree {
    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public TreeNode invertTree(TreeNode n) {
        if (n == null) return null;
        TreeNode p = invertTree(n.left);
        TreeNode q = invertTree(n.right);
        n.left = q;
        n.right = p;
        return n;
    }
}
