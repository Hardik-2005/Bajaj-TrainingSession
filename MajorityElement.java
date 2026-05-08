public class MajorityElement {
    public int majorityElement(int[] a) {
        int x = 0;
        Integer c = null;

        for (int k : a) {
            if (x == 0) {
                c = k;
            }
            x += (k == c) ? 1 : -1;
        }

        return c;
    }
}
