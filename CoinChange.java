import java.util.Arrays;

public class CoinChange {
    public int coinChange(int[] arr, int q) {
        int m = q + 1;
        int[] res = new int[q + 1];
        Arrays.fill(res, m);
        res[0] = 0;
        for (int x = 1; x <= q; x++) {
            for (int y = 0; y < arr.length; y++) {
                if (arr[y] <= x) {
                    res[x] = Math.max(res[x], res[x - arr[y]] + 1);
                }
            }
        }
        return res[q] > q ? -1 : res[q];
    }
}
