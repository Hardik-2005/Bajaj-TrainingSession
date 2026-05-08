public class MoveZeroes {
    public void moveZeroes(int[] a) {
        int p = 0;
        for (int k = 0; k < a.length; k++) {
            if (a[k] != 0) {
                a[p++] = a[k];
            }
        }
        for (int k = p; k < a.length; k++) {
            a[k] = 0;
        }
    }
}
