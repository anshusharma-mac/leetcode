class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        for (int j = 1; j < n; j++) {
            grid[0][j] += grid[0][j - 1];
        }

        for (int i = 1; i < m; i++) {
            int[] prev = grid[i - 1];
            int[] cur = grid[i];
            cur[0] += prev[0];
            for (int j = 1; j < n; j++) {
                cur[j] += (prev[j] < cur[j - 1]) ? prev[j] : cur[j - 1];
            }
        }
        return grid[m - 1][n - 1];
    }
}