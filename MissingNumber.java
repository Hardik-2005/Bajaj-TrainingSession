public class MissingNumber {
    public int missingNumber(int[] a) {
        int k = a.length;
        int exp = k * (k + 1) / 2;
        int act = 0;
        for (int v : a) {
            act += v;
        }
        return exp - act;
    }
}
