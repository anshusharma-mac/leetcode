class Solution {
    public int maximalRectangle(char[][] matrix) {
        int cols = matrix[0].length;
        int[] heights = new int[cols];
        int[] stack = new int[cols + 1];
        int max = 0;

        for (char[] row : matrix) {
            for (int j = 0; j < cols; j++) {
                heights[j] = row[j] == '1' ? heights[j] + 1 : 0;
            }

            int top = -1;

            for (int i = 0; i <= cols; i++) {
                int h = i == cols ? 0 : heights[i];

                while (top >= 0 && heights[stack[top]] >= h) {
                    int height = heights[stack[top--]];
                    int width = top < 0 ? i : i - stack[top] - 1;
                    max = Math.max(max, height * width);
                }

                stack[++top] = i;
            }
        }

        return max;
    }
}