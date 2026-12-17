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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode prevA = list1;
        // 1.Move to a-1 Node.
        for(int i = 0; i < a-1; i++){
            prevA = prevA.next;
        }

        ListNode afterB = prevA;

        //2.Move to b+1 Node

        for(int i = 0; i <= (b - a)+1; i++){
            afterB = afterB.next;
        }

        //3.Connect PrevA to list 2

        prevA.next = list2;

        //4.Find the Tail of List2

        ListNode tail = list2;
        while(tail.next != null){
            tail = tail.next;
        }

        //connect tail to afterB
        tail.next = afterB;

        return list1;

    }
}