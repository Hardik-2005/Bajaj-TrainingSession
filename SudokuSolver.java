public class SudokuSolver {
    public void solveSudoku(char[][] b) {
        solve(b);
    }
    
    private boolean solve(char[][] b) {
        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                if (b[x][y] == '.') {
                    for (char ch = '1'; ch <= '9'; ch++) {
                        if (isValid(b, x, y, ch)) {
                            b[x][y] = ch;
                            if (solve(b))
                                return true;
                            else
                                b[x][y] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    
    private boolean isValid(char[][] b, int r, int c, char ch) {
        for (int x = 0; x < 9; x++) {
            if (b[x][c] != '.' && b[x][c] == ch) return false;
            if (b[r][x] != '.' && b[r][x] == ch) return false;
            if (b[3 * (r / 3) + x / 3][3 * (c / 3) + x % 3] != '.' && 
                b[3 * (r / 3) + x / 3][3 * (c / 3) + x % 3] == ch) return false;
        }
        return true;
    }
}
