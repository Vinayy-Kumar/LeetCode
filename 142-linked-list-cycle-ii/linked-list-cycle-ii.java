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
        ListNode curr = head;
        ListNode fast = head;

        int count = 0 ;
        while(fast != null && fast.next != null){
            curr = curr.next;
            fast = fast.next.next;

            if(curr == fast){
                curr = head;

                while(curr != fast){
                    curr = curr.next;
                    fast = fast.next;
                    count++;
                    }
                  return curr;  
                }
            }
        return null;
        }
 }