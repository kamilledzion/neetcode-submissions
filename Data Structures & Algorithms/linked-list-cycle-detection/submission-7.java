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
    public boolean hasCycle(ListNode head) {
        var slow = head;
        var fast = head;

        if (head == null || head.next == null) {
            return false;
        }

        while (slow != null && fast != null) {
            slow = slow.next;

            fast = fast.next;
            if (fast == null) {
                return false;
            }
            fast = fast.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
