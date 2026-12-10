class Solution {
    public int minCut(String s) {
        char[] c = s.toCharArray();
        int n = c.length;
        int[] dp = new int[n + 1];

        for (int i = 0; i <= n; i++) {
            dp[i] = i - 1;
        }

        for (int i = 0; i < n; i++) {
            for (int l = i, r = i; l >= 0 && r < n && c[l] == c[r]; l--, r++) {
                if (dp[l] + 1 < dp[r + 1]) {
                    dp[r + 1] = dp[l] + 1;
                }
            }
            for (int l = i, r = i + 1; l >= 0 && r < n && c[l] == c[r]; l--, r++) {
                if (dp[l] + 1 < dp[r + 1]) {
                    dp[r + 1] = dp[l] + 1;
                }
            }
        }

        return dp[n];
    }
}