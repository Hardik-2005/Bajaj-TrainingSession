public class LeftRotation {
    public int[] rotateLeft(int r, int[] a) {
        int k = a.length;
        int[] out = new int[k];
        for (int x = 0; x < k; x++) {
            out[x] = a[(x + r) % k];
        }
        return out;
    }
}
