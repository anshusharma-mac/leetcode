import java.util.*;

class Solution {
    private List<List<String>> res = new ArrayList<>();
    private boolean[] cols;
    private boolean[] diag1;
    private boolean[] diag2;
    private int[] queens;
    private int n;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        cols = new boolean[n];
        diag1 = new boolean[2 * n - 1];
        diag2 = new boolean[2 * n - 1];
        queens = new int[n];

        backtrack(0);
        return res;
    }

    private void backtrack(int row) {
        if (row == n) {
            res.add(build());
            return;
        }

        for (int c = 0; c < n; c++) {
            int d1 = row + c;
            int d2 = row - c + n - 1;

            if (cols[c] || diag1[d1] || diag2[d2]) continue;

            cols[c] = diag1[d1] = diag2[d2] = true;
            queens[row] = c;

            backtrack(row + 1);

            cols[c] = diag1[d1] = diag2[d2] = false;
        }
    }

    private List<String> build() {
        List<String> board = new ArrayList<>();
        for (int r = 0; r < n; r++) {
            char[] line = new char[n];
            Arrays.fill(line, '.');
            line[queens[r]] = 'Q';
            board.add(new String(line));
        }
        return board;
    }
}