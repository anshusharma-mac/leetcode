class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        char[] w = word.toCharArray();

        int[] freq = new int[128];
        for (char[] row : board) {
            for (char c : row) freq[c]++;
        }
        for (char c : w) {
            if (--freq[c] < 0) return false;
        }

        if (freq[w[0]] > freq[w[w.length - 1]]) {
            reverse(w);
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, w, i, j, 0)) return true;
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, char[] w, int i, int j, int idx) {
        if (idx == w.length) return true;
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) return false;
        if (board[i][j] != w[idx]) return false;

        char tmp = board[i][j];
        board[i][j] = '#';

        boolean found = dfs(board, w, i + 1, j, idx + 1)
                || dfs(board, w, i - 1, j, idx + 1)
                || dfs(board, w, i, j + 1, idx + 1)
                || dfs(board, w, i, j - 1, idx + 1);

        board[i][j] = tmp;
        return found;
    }

    private void reverse(char[] w) {
        int l = 0, r = w.length - 1;
        while (l < r) {
            char t = w[l];
            w[l] = w[r];
            w[r] = t;
            l++;
            r--;
        }
    }
}