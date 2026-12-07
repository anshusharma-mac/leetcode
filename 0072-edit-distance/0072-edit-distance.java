class Solution {
    public int minDistance(String word1, String word2) {
        char[] a = word1.toCharArray();
        char[] b = word2.toCharArray();
        int s = 0, m = a.length, n = b.length;

        while (s < m && s < n && a[s] == b[s]) s++;
        while (m > s && n > s && a[m - 1] == b[n - 1]) {
            m--;
            n--;
        }

        int lenA = m - s, lenB = n - s;
        if (lenA == 0) return lenB;
        if (lenB == 0) return lenA;

        int[] dp = new int[lenB + 1];
        for (int j = 0; j <= lenB; j++) {
            dp[j] = j;
        }

        for (int i = 1; i <= lenA; i++) {
            int prev = dp[0];
            dp[0] = i;
            char c = a[s + i - 1];

            for (int j = 1; j <= lenB; j++) {
                int temp = dp[j];

                if (c == b[s + j - 1]) {
                    dp[j] = prev;
                } else {
                    int min = prev < temp ? prev : temp;
                    if (dp[j - 1] < min) min = dp[j - 1];
                    dp[j] = min + 1;
                }
                prev = temp;
            }
        }
        return dp[lenB];
    }
}