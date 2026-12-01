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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode q=head;
        if (head == null) {
            return null;
        }
        while (q.next != null) {
            if (q.val == q.next.val) {
                q.next = q.next.next;
            } else {
                q = q.next;
            }
        }
        return head;
    }
}