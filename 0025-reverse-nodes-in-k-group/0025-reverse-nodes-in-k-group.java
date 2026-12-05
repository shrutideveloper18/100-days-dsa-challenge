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
    void reverse(ListNode head, int times) {
        ListNode curr = head;
        ListNode prev = null;
        while (times != 0 && curr != null) {
            ListNode nex = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nex;
            times--;
        }
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode left = head;
        ListNode right;
        ListNode res = null;
        ListNode prevleft = null;
        int size = k;
        while (true) {
            if (left == null) {
                if (prevleft != null) {
                    prevleft.next = null;
                }
                break;
            }
            right = left;
            for (int i = 0; i < size - 1; i++) {
                if (right == null) {
                    break;
                } else {
                    right = right.next;
                }
            }
            if (right != null) {
                ListNode nextleft = right.next;
                reverse(left, size);
                if (prevleft != null) {
                    prevleft.next = right;
                }
                if (res == null) {
                    res = right;
                }
                prevleft = left;
                left = nextleft;
            } else {
                if (prevleft != null) {
                    prevleft.next = left;
                }
                if (res == null) {
                    res = left;
                }
                break;
            }
        }
        return res;
    }
}