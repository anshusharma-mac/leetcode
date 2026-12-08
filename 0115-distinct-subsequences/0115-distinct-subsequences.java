class Solution {
    public int numDistinct(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (n > m) {
            return 0;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;

        for (int i = 0; i < m; i++) {
            char sc = s.charAt(i);
            int maxJ = Math.min(n - 1, i);
            for (int j = maxJ; j >= 0; j--) {
                if (sc == t.charAt(j)) {
                    dp[j + 1] += dp[j];
                }
            }
        }

        return (int) dp[n];
    }
}