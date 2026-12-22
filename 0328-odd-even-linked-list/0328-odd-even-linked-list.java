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
    public ListNode oddEvenList(ListNode head) {
        if(head==null){
            return null;
        }
        if(head.next==null){
            return head;
        }
        ListNode even = head.next;
        ListNode odd = head;
        ListNode evenhead = head.next;
        ListNode oddhead = head;
        ListNode temp = even;
        int count = 2;
        while(temp!=null){
            ListNode next = temp.next;
           if(count%2!=0){
            odd.next = temp;
            odd = odd.next;
           }else{
            even.next = temp;
            even = even.next;
           }
           count++;
           temp = next;
        }
        odd.next = evenhead;
        even.next = null;
        return oddhead;
    }
}