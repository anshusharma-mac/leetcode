class Solution {
    public Node connect(Node root) {
        Node curr = root;
        Node dummy = new Node(0);

        while (curr != null) {
            Node tail = dummy;
            while (curr != null) {
                if (curr.left != null) {
                    tail.next = curr.left;
                    tail = tail.next;
                }
                if (curr.right != null) {
                    tail.next = curr.right;
                    tail = tail.next;
                }
                curr = curr.next;
            }
            curr = dummy.next;
            dummy.next = null;
        }

        return root;
    }
}