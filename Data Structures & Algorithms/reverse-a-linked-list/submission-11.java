/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode newHead = null;

        if (head == null || head.next == null) {
            return head;
        }

        while (head.next != null) {
            if (newHead == null) {
                newHead = new ListNode(head.next.val, new ListNode(head.val));
            } else {
                newHead = new ListNode(head.next.val, newHead);
            }

            head = head.next;
        }

        return newHead;
    }
}
