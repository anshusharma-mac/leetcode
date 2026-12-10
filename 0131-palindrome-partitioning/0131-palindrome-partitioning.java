class Solution {
    private final List<List<String>> res = new ArrayList<>();
    private final List<String> path = new ArrayList<>();
    private boolean[][] pal;
    private String[][] sub;
    private String s;
    private int n;

    public List<List<String>> partition(String s) {
        this.s = s;
        n = s.length();
        pal = new boolean[n][n];
        sub = new String[n][n];

        for (int c = 0; c < n; c++) {
            expand(c, c);
            expand(c, c + 1);
        }

        dfs(0);
        return res;
    }

    private void expand(int l, int r) {
        while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
            pal[l][r] = true;
            sub[l][r] = s.substring(l, r + 1);
            l--;
            r++;
        }
    }

    private void dfs(int start) {
        if (start == n) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < n; end++) {
            if (pal[start][end]) {
                path.add(sub[start][end]);
                dfs(end + 1);
                path.remove(path.size() - 1);
            }
        }
    }
}