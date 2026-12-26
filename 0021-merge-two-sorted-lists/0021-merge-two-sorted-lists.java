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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode first = list1;
        ListNode second = list2;
        ListNode dummy = new ListNode(0);
        ListNode result = dummy;

        while(first != null && second != null){
            if(first.val <= second.val){
                result.next = first;
                result = result.next;
                first = first.next; 
            }else{
                result.next = second;
                result = result.next;
                second = second.next;
            }
        }
            if(first != null){
                result.next = first;
            } else{
                result.next = second;
            }
        return dummy.next;
    }
}