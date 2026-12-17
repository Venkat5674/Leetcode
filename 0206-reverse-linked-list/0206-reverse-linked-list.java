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
    public ListNode reverseList(ListNode head) {
      ListNode Prev = null;
      ListNode current = head;
      ListNode Next;

      while(current != null){
        Next = current.next;
        current.next = Prev;
        Prev = current;
        current = Next;
      } 
      head = Prev;
      return head; 
    }
}