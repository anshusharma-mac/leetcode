class Solution {
    private ListNode curr;

    public TreeNode sortedListToBST(ListNode head) {
        int size = 0;

        for (ListNode node = head; node != null; node = node.next) {
            size++;
        }

        curr = head;
        return build(0, size - 1);
    }

    private TreeNode build(int low, int high) {
        if (low > high) {
            return null;
        }

        int mid = (low + high) >>> 1;
        TreeNode left = build(low, mid - 1);

        TreeNode node = new TreeNode(curr.val);
        node.left = left;
        curr = curr.next;
        node.right = build(mid + 1, high);

        return node;
    }
}