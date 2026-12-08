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
        if(head == null) return null;
        ListNode temp = head;
        ListNode temp1 = head;
        int len = 0;
        while(temp!=null){
            temp = temp.next;
            len++;
        }
        temp = head;
        k=k%len;
        if(k == 0) return head;
        int idx = len-k;
        for(int i =1;i<idx;i++){
            temp =temp.next;
        }
        temp1 = temp.next;
        ListNode result = temp1;
        temp.next = null;
        for(int i =1;i<k;i++){
            temp1 = temp1.next;
        }
        temp1.next = head;
        return result;
    }
}