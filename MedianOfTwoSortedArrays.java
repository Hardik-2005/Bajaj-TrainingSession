public class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] a, int[] b) {
        if (a.length > b.length) {
            return findMedianSortedArrays(b, a);
        }
        int p = a.length, q = b.length;
        int l = 0, h = p;
        while (l <= h) {
            int px = (l + h) / 2;
            int py = (p + q + 1) / 2 - px;
            
            int l1 = (px == 0) ? Integer.MIN_VALUE : a[px - 1];
            int r1 = (px == p) ? Integer.MAX_VALUE : a[px];
            
            int l2 = (py == 0) ? Integer.MIN_VALUE : b[py - 1];
            int r2 = (py == q) ? Integer.MAX_VALUE : b[py];
            
            if (l1 <= r2 && l2 <= r1) {
                if ((p + q) % 2 == 0) {
                    return ((double)Math.max(l1, l2) + Math.min(r1, r2)) / 2;
                } else {
                    return (double)Math.max(l1, l2);
                }
            } else if (l1 > r2) {
                h = px - 1;
            } else {
                l = px + 1;
            }
        }
        throw new IllegalArgumentException();
    }
}
