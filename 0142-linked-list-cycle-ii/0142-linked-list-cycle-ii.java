/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        if(head==null ||head.next==null) return null;
        Set<ListNode> set=new HashSet<>();
        ListNode curr=head;
        
        while(curr.next!=null){
            if(set.contains(curr))
                return curr;  //returns value which is the pos
            set.add(curr);
            curr=curr.next;
        }
        return null;
    }
}