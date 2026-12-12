/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashSet<ListNode>set=new HashSet<>();
        ListNode temp=headA;
        while(temp!=null){
            set.add(temp);
            temp=temp.next;
        }
       ListNode tem=headB;
       ListNode intersect=null;
        while(tem!=null){
            if(set.contains(tem)){
                intersect=tem;
                break;
            }
            set.add(tem);
            tem=tem.next;
        }
        return intersect;
        
    }
}