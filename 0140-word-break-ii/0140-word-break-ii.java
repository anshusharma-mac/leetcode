class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        List<String>[] at = new List[n];

        for (int i = 0; i < n; i++) {
            at[i] = new ArrayList<>();
        }

        for (String w : wordDict) {
            for (int i = s.indexOf(w); i >= 0; i = s.indexOf(w, i + 1)) {
                at[i].add(w);
            }
        }

        boolean[] ok = new boolean[n + 1];
        ok[n] = true;

        for (int i = n - 1; i >= 0; i--) {
            for (String w : at[i]) {
                if (ok[i + w.length()]) {
                    ok[i] = true;
                    break;
                }
            }
        }

        List<String> res = new ArrayList<>();
        if (ok[0]) {
            dfs(0, at, ok, new StringBuilder(), res);
        }
        return res;
    }

    private void dfs(int i, List<String>[] at, boolean[] ok, StringBuilder sb, List<String> res) {
        if (i == at.length) {
            res.add(sb.substring(0, sb.length() - 1));
            return;
        }

        int len = sb.length();

        for (String w : at[i]) {
            if (ok[i + w.length()]) {
                sb.append(w).append(' ');
                dfs(i + w.length(), at, ok, sb, res);
                sb.setLength(len);
            }
        }
    }
}