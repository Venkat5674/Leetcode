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
    public int[] nodesBetweenCriticalPoints(ListNode head) {
        int first = -1;
        int previous = -1;

        int min = Integer.MAX_VALUE;
        int max = -1;

        int position =1;
        ListNode prev = head;
        ListNode curr = head.next;

        while(curr != null && curr.next != null){
            if(curr.val > prev.val && curr.val > curr.next.val){
                if(first == -1){
                    first = position;
                }else{
                    min = Math.min(min, position-previous);
                    max = position - first;
                }
                previous = position;
            }
            else if (curr.val < prev.val && curr.val < curr.next.val) {

                if (first == -1) {
                    first = position;
                } else {
                    min = Math.min(min, position - previous);
                    max = position - first;
                }

                previous = position;
            }
            prev = curr;
            curr = curr.next;
            position++;
        }
        if(first == -1 || min == Integer.MAX_VALUE){
            return new int[]{-1, -1};
        }
        return new int[]{min, max};
    }
}