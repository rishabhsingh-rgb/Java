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
    static ListNode midPoint(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null){
            fast=fast.next;
            if(fast!=null){
                fast=fast.next;
                slow=slow.next;
            }
        }
        return slow;
    }
    static ListNode reverse(ListNode head){
        ListNode pre=null;
        ListNode current=head;
        ListNode nextNode=head;
        while(current!=null){
            nextNode=current.next;
            current.next=pre;
            pre=current;
            current=nextNode;
        }
        head=pre;
        return head;
    }
    public boolean isPalindrome(ListNode head) {
        ListNode mid=midPoint(head);
        ListNode revHead=reverse(mid);
        while(head!=mid){
            if(head.val==revHead.val){
                head=head.next;
                revHead=revHead.next;
            }
            else{
                return false;
            }
        }
        return true;
    }
}
