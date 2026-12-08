class Solution {
    private Boolean[][][] memo;
    private char[] a, b;

    public boolean isScramble(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        int n = a.length;
        memo = new Boolean[n][n][n + 1];
        return solve(0, 0, n);
    }

    private boolean solve(int i, int j, int len) {
        if (memo[i][j][len] != null) {
            return memo[i][j][len];
        }

        int[] count = new int[26];
        boolean same = true;

        for (int k = 0; k < len; k++) {
            if (a[i + k] != b[j + k]) {
                same = false;
            }
            count[a[i + k] - 'a']++;
            count[b[j + k] - 'a']--;
        }

        if (same) {
            return memo[i][j][len] = true;
        }

        for (int c : count) {
            if (c != 0) {
                return memo[i][j][len] = false;
            }
        }

        for (int k = 1; k < len; k++) {
            if (solve(i, j, k) && solve(i + k, j + k, len - k)) {
                return memo[i][j][len] = true;
            }
            if (solve(i, j + len - k, k) && solve(i + k, j, len - k)) {
                return memo[i][j][len] = true;
            }
        }

        return memo[i][j][len] = false;
    }
}