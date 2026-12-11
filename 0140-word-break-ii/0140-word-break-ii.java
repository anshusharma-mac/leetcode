class Solution {
    private Map<Integer, List<String>> memo = new HashMap<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        return solve(s, 0, new HashSet<>(wordDict));
    }

    private List<String> solve(String s, int start, Set<String> words) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= Math.min(s.length(), start + 10); end++) {
            String word = s.substring(start, end);
            if (words.contains(word)) {
                for (String rest : solve(s, end, words)) {
                    result.add(rest.isEmpty() ? word : word + " " + rest);
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}