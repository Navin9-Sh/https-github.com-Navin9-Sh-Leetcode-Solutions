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

    public boolean isPalindrome(ListNode head) {
        if(head.next==null) return true;
        //creating deep copy
        ListNode Newhead = new ListNode(head.val);
        ListNode t1 = head.next;
        ListNode t2 = Newhead;
        while(t1!=null){
            ListNode temp = new ListNode(t1.val);
            t2.next = temp;
            t2 = t2.next;
            t1 = t1.next;
        }
        Newhead = reverseList(Newhead);
        t1 = head;
        t2 = Newhead;
        while(t1!=null){
            if(t1.val!=t2.val) return false;
            else {
                t2 = t2.next;
                t1 = t1.next;
            }
        }
        return true;
    }
}