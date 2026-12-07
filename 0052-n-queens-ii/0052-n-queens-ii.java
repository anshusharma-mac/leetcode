class Solution {
    private int count;
    private int full;

    public int totalNQueens(int n) {
        count = 0;
        full = (1 << n) - 1;
        solve(0, 0, 0);
        return count;
    }

    private void solve(int cols, int d1, int d2) {
        if (cols == full) {
            count++;
            return;
        }

        int avail = full & ~(cols | d1 | d2);
        while (avail != 0) {
            int bit = avail & -avail;
            avail -= bit;
            solve(cols | bit, ((d1 | bit) << 1) & full, (d2 | bit) >> 1);
        }
    }
}