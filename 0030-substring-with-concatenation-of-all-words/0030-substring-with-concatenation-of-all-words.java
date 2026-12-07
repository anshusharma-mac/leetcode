import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        int n = s.length();
        int count = words.length;
        int len = words[0].length();

        Map<String, Integer> need = new HashMap<>();
        for (String w : words) {
            need.put(w, need.getOrDefault(w, 0) + 1);
        }

        for (int offset = 0; offset < len; offset++) {
            int left = offset;
            int matched = 0;
            Map<String, Integer> window = new HashMap<>();

            for (int right = offset; right + len <= n; right += len) {
                String word = s.substring(right, right + len);

                if (need.containsKey(word)) {
                    window.put(word, window.getOrDefault(word, 0) + 1);
                    matched++;

                    while (window.get(word) > need.get(word)) {
                        String leftWord = s.substring(left, left + len);
                        window.put(leftWord, window.get(leftWord) - 1);
                        matched--;
                        left += len;
                    }

                    if (matched == count) {
                        res.add(left);
                        String leftWord = s.substring(left, left + len);
                        window.put(leftWord, window.get(leftWord) - 1);
                        matched--;
                        left += len;
                    }
                } else {
                    window.clear();
                    matched = 0;
                    left = right + len;
                }
            }
        }
        return res;
    }
}