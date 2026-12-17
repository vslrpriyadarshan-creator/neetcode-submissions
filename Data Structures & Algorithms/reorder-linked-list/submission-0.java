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
    public void reorderList(ListNode head) {

        ListNode slow = head, fast= head;
        //find mid using fast and slow pointer
        while(fast != null && fast.next != null){

            slow = slow.next;
            fast = fast.next.next;
        }

        //reverse the position from mid
        ListNode second = slow.next;
        slow.next = null;

        ListNode prev = null;
        ListNode current = second;
        
        while (current!= null){
           ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        ListNode first = head;
        second = prev;

        //merge two halves
        while(second != null){
           ListNode firstNext = first.next;
           ListNode secondNext = second.next;

            first.next = second;
            second.next = firstNext;

            first = firstNext;
            second = secondNext;
        }

    }
}
