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
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head, fast = head;

        while (fast!= null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        //reverse a craete a new List
        ListNode prev = null, current = slow, next = null;
        while(current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // compare the values in both the list from start till mid if both are same return true

        ListNode start = head;
        ListNode mid = prev;

        while( mid != null){
            if(mid.val != start.val){
                return false;
            }
            start = start.next;
            mid = mid.next;
        }

        return true;
    }
}