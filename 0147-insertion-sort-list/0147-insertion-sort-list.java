class Solution {
    public ListNode insertionSortList(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode last = head;
        ListNode curr = head.next;

        while (curr != null) {
            if (curr.val >= last.val) {
                last = curr;
            } else {
                ListNode prev = dummy;

                while (prev.next.val <= curr.val) {
                    prev = prev.next;
                }

                last.next = curr.next;
                curr.next = prev.next;
                prev.next = curr;
            }

            curr = last.next;
        }

        return dummy.next;
    }
}