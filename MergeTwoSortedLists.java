public class MergeTwoSortedLists {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode mergeTwoLists(ListNode p, ListNode q) {
        ListNode d = new ListNode(-1);
        ListNode c = d;
        
        while (p != null && q != null) {
            if (p.val <= q.val) {
                c.next = p;
                p = p.next;
            } else {
                c.next = q;
                q = q.next;
            }
            c = c.next;
        }
        
        c.next = p == null ? q : p;
        return d.next;
    }
}
