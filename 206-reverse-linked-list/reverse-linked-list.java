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
    public ListNode reverseList(ListNode head) {
        ArrayDeque<Integer>stack = new ArrayDeque<>();
        ListNode temp = head;
        while(head!=null){
            stack.push(head.val);
            head = head.next;
        }

        head = temp;
        while(!stack.isEmpty()){
            int n = stack.pop();
            head.val = n;
            head = head.next;
        }
        return temp;
    }
}