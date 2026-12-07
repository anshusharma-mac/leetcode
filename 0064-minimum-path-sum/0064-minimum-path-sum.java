class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        for (int j = 1; j < n; j++) {
            grid[0][j] += grid[0][j - 1];
        }

        for (int i = 1; i < m; i++) {
            grid[i][0] += grid[i - 1][0];
            int[] row = grid[i];
            int[] prev = grid[i - 1];
            for (int j = 1; j < n; j++) {
                row[j] += (row[j - 1] < prev[j]) ? row[j - 1] : prev[j];
            }
        }
        return grid[m - 1][n - 1];
    }
}