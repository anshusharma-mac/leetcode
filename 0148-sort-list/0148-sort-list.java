class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        int n = 0;
        for (ListNode p = head; p != null; p = p.next) {
            n++;
        }

        ListNode dummy = new ListNode(0, head);

        for (int step = 1; step < n; step <<= 1) {
            ListNode prev = dummy;
            ListNode curr = dummy.next;

            while (curr != null) {
                ListNode left = curr;
                ListNode right = split(left, step);
                curr = split(right, step);
                prev = merge(left, right, prev);
            }
        }

        return dummy.next;
    }

    private ListNode split(ListNode node, int step) {
        for (int i = 1; node != null && i < step; i++) {
            node = node.next;
        }

        if (node == null) {
            return null;
        }

        ListNode next = node.next;
        node.next = null;
        return next;
    }

    private ListNode merge(ListNode a, ListNode b, ListNode prev) {
        ListNode tail = prev;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        tail.next = (a != null) ? a : b;

        while (tail.next != null) {
            tail = tail.next;
        }

        return tail;
    }
}