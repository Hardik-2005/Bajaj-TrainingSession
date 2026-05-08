public class MergeSortedArray {
    public void merge(int[] a, int p, int[] b, int q) {
        int x = p - 1;
        int y = q - 1;
        int z = p + q - 1;
        
        while (x >= 0 && y >= 0) {
            if (a[x] > b[y]) {
                a[z--] = a[x--];
            } else {
                a[z--] = b[y--];
            }
        }
        while (y >= 0) {
            a[z--] = b[y--];
        }
    }
}
