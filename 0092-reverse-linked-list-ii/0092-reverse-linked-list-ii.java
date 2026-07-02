class Solution {
    public ListNode reverseList(ListNode head) {
        //iterative method
        ListNode curr = head;
        ListNode prev = null;
        ListNode nxt = head; //  head/null-we can write both
        while(curr!=null){
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
        return prev;
    }    
    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode a = null;
        ListNode b = null;
        ListNode c = null;
        ListNode d = null;
        int pos = 1;
        ListNode temp = head;

        while(temp!=null){
            if(pos==left-1) a = temp;
            if(pos==left) b = temp;
            if(pos==right) c = temp;
            if(pos==right+1) d = temp;
            temp = temp.next;
            pos++;
        }
        if(a!=null) a.next=null;
        if(c!=null) c.next=null;
        reverseList(b);
        if(a!=null) a.next=c;
        b.next=d;
        if(a==null) return c;
        return head;
    }
}