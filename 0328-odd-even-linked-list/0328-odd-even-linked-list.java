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

 /*
 이건 어떻게 푸느냐.... 하. 도전이다. 진짜 하루하루가 도전이다 도전.
 O(n) time / O(1) space
 1,2,3,4,5
 1,3,5,2,4
 1-> 2 -> 3 -> 4 -> 5
there's two head.
1, 2;
1-> 3 (1head)
2-> 4
3-> 5
4-> null;
5-> 2 (2head)
like this. I think?
 */

class Solution {
    public ListNode oddEvenList(ListNode head) {
        if(head==null){
            return null;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = even;

        while(even!=null && even.next != null){
            odd.next = even.next;
            odd = odd.next;
            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
    }
}