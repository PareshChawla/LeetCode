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
ListNode addTwoNumbers(ListNode a,ListNode b) {
ListNode dummy=new ListNode(0),tail=dummy; int carry=0;
while (a!=null || b!=null || carry!=0) {
int total=carry;
if (a!=null) { total+=a.val; a=a.next; }
if (b!=null) { total+=b.val; b=b.next; }
tail.next=new ListNode(total%10); tail=tail.next; carry=total/10;
}
return dummy.next;
}
}
