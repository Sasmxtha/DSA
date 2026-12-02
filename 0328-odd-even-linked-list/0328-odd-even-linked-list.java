class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while (even != null && even.next != null) {
            odd.next = even.next;  // connect to next odd node
            odd = odd.next;

            even.next = odd.next;  // connect to next even node
            even = even.next;
        }

        odd.next = evenHead;       // append even chain after odd chain
        return head;
    }
}