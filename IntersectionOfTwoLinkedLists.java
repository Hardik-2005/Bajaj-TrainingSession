public class IntersectionOfTwoLinkedLists {
    public class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public ListNode getIntersectionNode(ListNode p, ListNode q) {
        if (p == null || q == null) return null;
        ListNode x = p;
        ListNode y = q;
        while (x != y) {
            x = x == null ? q : x.next;
            y = y == null ? p : y.next;
        }
        return x;
    }
}
