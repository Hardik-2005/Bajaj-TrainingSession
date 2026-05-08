public class BinarySearch {
    public int search(int[] vals, int t) {
        int p = 0, q = vals.length - 1;
        while (p <= q) {
            int m = p + (q - p) / 2;
            if (vals[m] == t) return m;
            if (vals[m] < t) p = m + 1;
            else q = m - 1;
        }
        return -1;
    }
}
