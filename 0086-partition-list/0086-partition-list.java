class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode a = new ListNode(-1);
        ListNode b = new ListNode(-1);
        ListNode temp = head;
        ListNode temp_a = a;
        ListNode temp_b = b;
        while(temp!=null){
            if(temp.val<x){
                temp_a.next = temp;
                temp = temp.next;
                temp_a = temp_a.next;
            }
            else{
                temp_b.next = temp;
                temp = temp.next;
                temp_b = temp_b.next;
            }
        }
        temp_b.next=null;//last node
        a=a.next;
        b=b.next;
        if(a==null) return b; //most important line, debug kiya hai, saare test cases pass ni ho rhe the
        temp_a.next = b;// list A attached to list B
        return a;
    }
}