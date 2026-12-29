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
    public ListNode deleteMiddle(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
        ListNode pre=head;
        if(head.next==null){
            head=null;
            return head;
        }
        while(fast!=null){
            fast=fast.next;
            if(fast!=null){
                pre=slow;
                fast=fast.next;
                slow=slow.next;
            }
        }
        pre.next=slow.next;
        slow.next=null;
        return head;

    }
}
