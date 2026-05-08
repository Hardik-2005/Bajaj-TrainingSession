public class TrappingRainWater {
    public int trap(int[] a) {
        if (a == null || a.length == 0) return 0;
        int p = 0, q = a.length - 1;
        int max1 = 0, max2 = 0;
        int out = 0;
        
        while (p < q) {
            if (a[p] < a[q]) {
                if (a[p] >= max1) max1 = a[p];
                else out += max1 - a[p];
                p++;
            } else {
                if (a[q] >= max2) max2 = a[q];
                else out += max2 - a[q];
                q--;
            }
        }
        return out;
    }
}
