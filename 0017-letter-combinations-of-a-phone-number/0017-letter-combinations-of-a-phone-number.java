import java.util.*;

class Solution {
    private final String[] map = {
        "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.length() == 0) return res;

        backtrack(digits, 0, new StringBuilder(), res);
        return res;
    }

    private void backtrack(String digits, int idx, StringBuilder cur, List<String> res) {
        // one letter chosen for every digit
        if (idx == digits.length()) {
            res.add(cur.toString());
            return;
        }

        String letters = map[digits.charAt(idx) - '0'];
        for (char c : letters.toCharArray()) {
            cur.append(c);                       // choose
            backtrack(digits, idx + 1, cur, res); // explore
            cur.deleteCharAt(cur.length() - 1);   // undo
        }
    }
}