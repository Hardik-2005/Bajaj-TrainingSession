public class StringCompression {
    public int compress(char[] a) {
        int x = 0, p = 0;
        while (p < a.length) {
            int q = p;
            while (q < a.length && a[q] == a[p]) {
                q++;
            }
            a[x++] = a[p];
            if (q - p > 1) {
                String s = q - p + "";
                for (char c : s.toCharArray()) {
                    a[x++] = c;
                }
            }
            p = q;
        }
        return x;
    }
}
