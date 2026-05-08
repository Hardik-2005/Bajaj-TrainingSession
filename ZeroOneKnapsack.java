public class ZeroOneKnapsack {
    public int knapSack(int max, int[] w1, int[] v1, int k) {
        int[][] res = new int[k + 1][max + 1];
        
        for (int p = 0; p <= k; p++) {
            for (int q = 0; q <= max; q++) {
                if (p == 0 || q == 0)
                    res[p][q] = 0;
                else if (w1[p - 1] <= q)
                    res[p][q] = Math.max(v1[p - 1] + res[p - 1][q - w1[p - 1]], res[p - 1][q]);
                else
                    res[p][q] = res[p - 1][q];
            }
        }
        return res[k][max];
    }
}
