public class MinimumPathSum {
    public int minPathSum(int[][] m) {
        int r = m.length;
        int c = m[0].length;
        int[][] res = new int[r][c];
        res[0][0] = m[0][0];
        
        for (int x = 1; x < r; x++) 
            res[x][0] = res[x-1][0] + m[x][0];
        for (int y = 1; y < c; y++) 
            res[0][y] = res[0][y-1] + m[0][y];
            
        for (int x = 1; x < r; x++) {
            for (int y = 1; y < c; y++) {
                res[x][y] = Math.min(res[x-1][y], res[x][y-1]) + m[x][y];
            }
        }
        return res[r-1][c-1];
    }
}
