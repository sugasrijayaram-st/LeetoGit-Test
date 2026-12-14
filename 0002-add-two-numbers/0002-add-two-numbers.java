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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        int c = 0;

        ListNode head = null;

        while (l1 != null || l2 != null || c > 0) {

            int a = 0, b = 0;

            if (l1 != null)
                a = l1.val;

            if (l2 != null)
                b = l2.val;

            int s = a + b + c;

            int d = s % 10;
            c = s / 10;

            ListNode newNode = new ListNode(d);

            if (head == null) {
                head = newNode;
            } else {

                ListNode temp = head;

                while (temp.next != null) {
                    temp = temp.next;
                }

                temp.next = newNode;
            }

            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }

        return head;

    }
}