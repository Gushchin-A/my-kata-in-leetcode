class Solution {
    public int[][] largestLocal(int[][] grid) {
        int n = grid.length;
        int[][] maxLocal = new int[n - 2][n - 2];

        for (int i = 0; i <= n - 3; i++) {
            for (int j = 0; j <= n - 3; j++) {
                maxLocal[i][j] = getMaxFromMatrix(grid, i, j);
            }
        }

        return maxLocal;
    }

    private int getMaxFromMatrix(int[][] grid, int startR, int startC) {
        int endR = startR + 3;
        int endC = startC + 3;
        int max = 0;

        for (int i = startR; i < endR; i++) {
            for (int j = startC; j < endC; j++) {
                max = Math.max(max, grid[i][j]);
            }
        }

        return max;
    }
}
