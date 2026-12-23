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
        Map<ListNode,Integer> map=new HashMap<>();
        ListNode curr=head;
        int i=0;
        while(curr.next!=null){
            if(map.containsKey(curr))
                return curr;  //returns value which is the pos
            map.put(curr,i++);
            curr=curr.next;
        }
        return null;
    }
}