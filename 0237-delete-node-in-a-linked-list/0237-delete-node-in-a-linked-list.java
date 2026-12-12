/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        /* find before node
        // delete nextnode
        // how can I find head?
        // if the value starts with node.value
        // umm I dont know how I can do
        I can solve this problem to change next node and delete nextnode.
        */

        node.val = node.next.val;
        node.next = node.next.next;
    }
}