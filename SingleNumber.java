public class SingleNumber {
    public int singleNumber(int[] a) {
        int x = 0;
        for (int k : a) {
            x ^= k;
        }
        return x;
    }
}
