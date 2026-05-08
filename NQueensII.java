public class NQueensII {
    int ans = 0;
    
    public int totalNQueens(int k) {
        boolean[] c = new boolean[k];     
        boolean[] p1 = new boolean[2 * k];   
        boolean[] p2 = new boolean[2 * k];   
        backtracking(0, c, p1, p2, k);
        return ans;
    }
    
    public void backtracking(int r, boolean[] c, boolean[] p1, boolean []p2, int k) {
        if(r == k) ans++;

        for(int x = 0; x < k; x++) {
            int y1 = x - r + k;
            int y2 = x + r;
            if(c[x] || p1[y1] || p2[y2]) continue;
            
            c[x] = true; p1[y1] = true; p2[y2] = true;
            backtracking(r + 1, c, p1, p2, k);
            c[x] = false; p1[y1] = false; p2[y2] = false;
        }
    }
}
