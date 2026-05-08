import java.util.ArrayList;
import java.util.List;

public class NQueens {
    public List<List<String>> solveNQueens(int k) {
        char[][] b = new char[k][k];
        for(int x = 0; x < k; x++)
            for(int y = 0; y < k; y++)
                b[x][y] = '.';
        List<List<String>> out = new ArrayList<List<String>>();
        dfs(b, 0, out);
        return out;
    }
    
    private void dfs(char[][] b, int c, List<List<String>> out) {
        if(c == b.length) {
            out.add(construct(b));
            return;
        }
        for(int x = 0; x < b.length; x++) {
            if(validate(b, x, c)) {
                b[x][c] = 'Q';
                dfs(b, c + 1, out);
                b[x][c] = '.';
            }
        }
    }
    
    private boolean validate(char[][] b, int p, int q) {
        for(int x = 0; x < b.length; x++) {
            for(int y = 0; y < q; y++) {
                if(b[x][y] == 'Q' && (p + q == x + y || p + y == q + x || p == x))
                    return false;
            }
        }
        return true;
    }
    
    private List<String> construct(char[][] b) {
        List<String> out = new ArrayList<String>();
        for(int x = 0; x < b.length; x++) {
            String str = new String(b[x]);
            out.add(str);
        }
        return out;
    }
}
