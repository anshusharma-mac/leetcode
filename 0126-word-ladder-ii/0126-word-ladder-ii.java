class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return res;

        Map<String, List<String>> parents = new HashMap<>();
        Set<String> level = new HashSet<>();
        level.add(beginWord);
        dict.remove(beginWord);
        boolean found = false;

        while (!level.isEmpty() && !found) {
            Set<String> next = new HashSet<>();
            for (String word : level) {
                char[] arr = word.toCharArray();
                for (int i = 0; i < arr.length; i++) {
                    char orig = arr[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        arr[i] = c;
                        String nw = new String(arr);
                        if (dict.contains(nw)) {
                            next.add(nw);
                            parents.computeIfAbsent(nw, k -> new ArrayList<>()).add(word);
                            if (nw.equals(endWord)) found = true;
                        }
                    }
                    arr[i] = orig;
                }
            }
            dict.removeAll(next);
            level = next;
        }

        if (found) {
            LinkedList<String> path = new LinkedList<>();
            path.add(endWord);
            dfs(endWord, beginWord, parents, path, res);
        }
        return res;
    }

    private void dfs(String word, String beginWord, Map<String, List<String>> parents,
                     LinkedList<String> path, List<List<String>> res) {
        if (word.equals(beginWord)) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (String p : parents.getOrDefault(word, new ArrayList<>())) {
            path.addFirst(p);
            dfs(p, beginWord, parents, path, res);
            path.removeFirst();
        }
    }
}