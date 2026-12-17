/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */

/*
pattern:two pointer, LinkedList, ?
idea: go to the back. if they didn't same--> seperate them. that is nodes.and opposite.
complexity: O(n^2);
edge case: null / I didn't know about that ahah...
*/

public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int lengthA = length(headA);
        int lengthB = length(headB);

        while(lengthA>lengthB){
            headA = headA.next;
            lengthA--;
        }
        while(lengthB>lengthA){
            headB = headB.next;
            lengthB--;
        }

        while(headA!=headB){
            headA = headA.next;
            headB = headB.next;
        }

        return headA;
    }

    private int length(ListNode node){
        int len = 0;
        while(node.next!=null){
            node = node.next;
            len++;
        }
        return len;
    }
}