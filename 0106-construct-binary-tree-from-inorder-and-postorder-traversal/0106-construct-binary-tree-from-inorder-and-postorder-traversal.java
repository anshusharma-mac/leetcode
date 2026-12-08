class Solution {
    private int post;
    private int in;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        post = postorder.length - 1;
        in = inorder.length - 1;
        return build(inorder, postorder, Integer.MAX_VALUE);
    }

    private TreeNode build(int[] inorder, int[] postorder, int stop) {
        if (post < 0) {
            return null;
        }

        if (inorder[in] == stop) {
            in--;
            return null;
        }

        TreeNode node = new TreeNode(postorder[post--]);
        node.right = build(inorder, postorder, node.val);
        node.left = build(inorder, postorder, stop);

        return node;
    }
}