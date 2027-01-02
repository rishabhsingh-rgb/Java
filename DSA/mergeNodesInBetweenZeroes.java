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
    public ListNode mergeNodes(ListNode head) {
        ListNode ans=head;
        ListNode fast=head.next;
        int sum=0;
        while(fast!=null){
            if(fast.val!=0){
                sum+=fast.val;
                fast=fast.next;
            }
            else{
                ans.val=sum;
                sum=0;
                fast=fast.next;
                if(fast!=null){
                    ans=ans.next;
                }
            }
        } 
        ans.next=null;
        return head;   
    }
}
