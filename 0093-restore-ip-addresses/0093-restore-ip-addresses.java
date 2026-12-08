class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();

        if (s.length() >= 4 && s.length() <= 12) {
            backtrack(s, 0, 0, "", result);
        }

        return result;
    }

    private void backtrack(String s, int index, int parts, String current, List<String> result) {
        if (parts == 4) {
            if (index == s.length()) {
                result.add(current.substring(0, current.length() - 1));
            }
            return;
        }

        int num = 0;

        for (int i = index; i < s.length() && i < index + 3; i++) {
            num = num * 10 + (s.charAt(i) - '0');

            if (num > 255) {
                break;
            }

            backtrack(s, i + 1, parts + 1, current + num + ".", result);

            if (num == 0) {
                break;
            }
        }
    }
}