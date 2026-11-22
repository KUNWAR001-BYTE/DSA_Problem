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
    public ListNode swapPairs(ListNode head) {
         if(head == null || head.next == null){
            return head;
         }
        ListNode dummy = new ListNode(0);
        dummy.next = head;

         ListNode first = head;
         ListNode sec = head.next;
         ListNode prev = dummy;
        
        while(first != null &&sec != null){
            ListNode third = sec.next;
            sec.next = first;
            first.next = third;
            prev.next = sec;

            prev = first;
            first = third;
            if(third != null){
                sec = third.next;
            }
            else{
                sec = null;
            }
        }
        return dummy.next;
    }
}