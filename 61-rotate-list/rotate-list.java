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
    public ListNode rotateRight(ListNode head, int k) {
        if(k == 0 || head == null || head.next == null){
            return head;
        }
        int length = 1;
        ListNode tmp = head;
        while(tmp.next != null){
            tmp = tmp.next;
            length++;
        }
        

        k = k%length;
        if(k == 0) return head;
        tmp.next = head;
        int step = length-k-1;
        ListNode tail=head;
        while(step > 0){
            tail = tail.next;
            step--;
        }
       head = tail.next;
       tail.next = null;
       return head;
    }
}