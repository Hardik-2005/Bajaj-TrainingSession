public class UniquePaths {
    public int uniquePaths(int p, int q) {
        int[][] res = new int[p][q];
        for(int x = 0; x < p; x++){
            for(int y = 0; y < q; y++){
                if(x == 0 || y == 0)
                    res[x][y] = 1;
                else
                    res[x][y] = res[x-1][y] + res[x][y-1];
            }
        }
        return res[p-1][q-1];
    }
}
