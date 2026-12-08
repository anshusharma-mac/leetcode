class Solution {
    public int numDecodings(String s) {
        int next = 1;
        int nextNext = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            int curr = 0;

            if (s.charAt(i) != '0') {
                curr = next;

                if (i + 1 < s.length() && (s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i + 1) <= '6'))) {
                    curr += nextNext;
                }
            }

            nextNext = next;
            next = curr;
        }

        return next;
    }
}