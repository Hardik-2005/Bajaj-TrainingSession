public class FindPeakElement {
    public int findPeakElement(int[] arr) {
        int p = 0, q = arr.length - 1;
        while (p < q) {
            int m = p + (q - p) / 2;
            if (arr[m] > arr[m + 1]) {
                q = m;
            } else {
                p = m + 1;
            }
        }
        return p;
    }
}
