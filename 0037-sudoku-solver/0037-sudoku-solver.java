class Solution {
    private boolean[][] rows = new boolean[9][10];
    private boolean[][] cols = new boolean[9][10];
    private boolean[][] boxes = new boolean[9][10];

    public void solveSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int d = board[i][j] - '0';
                    rows[i][d] = true;
                    cols[j][d] = true;
                    boxes[(i / 3) * 3 + j / 3][d] = true;
                }
            }
        }
        solve(board, 0, 0);
    }

    private boolean solve(char[][] board, int r, int c) {
        if (r == 9) return true;

        int nextR = (c == 8) ? r + 1 : r;
        int nextC = (c == 8) ? 0 : c + 1;

        if (board[r][c] != '.') {
            return solve(board, nextR, nextC);
        }

        int box = (r / 3) * 3 + c / 3;

        for (int d = 1; d <= 9; d++) {
            if (rows[r][d] || cols[c][d] || boxes[box][d]) continue;

            board[r][c] = (char) ('0' + d);
            rows[r][d] = true;
            cols[c][d] = true;
            boxes[box][d] = true;

            if (solve(board, nextR, nextC)) return true;

            board[r][c] = '.';
            rows[r][d] = false;
            cols[c][d] = false;
            boxes[box][d] = false;
        }
        return false;
    }
}