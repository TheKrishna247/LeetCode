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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(-1);
        ListNode t = dummy;
        int carry = 0 , sum =0;
        while(l1 != null && l2 != null){
            sum = 0;
            if(l1.val + l2.val + carry <=9) {
                sum = l1.val +l2.val + carry;
                t.next = new ListNode (sum);
                t = t.next;
                carry =0;
                l1 = l1.next;
                l2 =l2.next;
            } 
            else if(l1.val+l2.val + carry >9){
                sum = l1.val+l2.val+carry;
                t.next = new ListNode (sum % 10 );
                t = t.next;
                carry = 1;
                l1 = l1.next;
                l2 = l2.next; 
            }
        }
        while(l1 != null){
            sum = 0;
            if(l1.val+carry<=9){
                sum = l1.val+carry;
                t.next = new ListNode (sum);
                t = t.next;
                l1 = l1.next;
                carry = 0;
            }
            else{
                sum = l1.val+carry;
                t.next = new ListNode (sum % 10);
                t = t.next;
                l1= l1.next;
                carry =1;
            }
        }
        while(l2 != null){
            sum = 0;
            if(l2.val+carry<=9){
                sum = l2.val+carry;
                t.next = new ListNode (sum);
                t = t.next;
                l2 = l2.next;
                carry = 0;
            }
            else{
                sum = l2.val+carry;
                t.next = new ListNode (sum % 10);
                t = t.next;
                l2= l2.next;
                carry =1;
            }
        }
        if(carry ==1 ){
            t.next = new ListNode (1);
        }
        return dummy.next;
    }
}