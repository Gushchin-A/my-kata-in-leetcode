class NeighborSum {
    private int[][] grid;

    public NeighborSum(int[][] grid) {
        this.grid = grid;
    }

    public int adjacentSum(int value) {
        int[] indices = getIndicesValue(grid, value);
        int i = indices[0];
        int j = indices[1];

        int sum = 0;

        if (i - 1 >= 0 && i - 1 < grid.length && j < grid[i].length) {
            sum += grid[i - 1][j];
        }

        if (i + 1 < grid.length && j < grid[i].length) {
            sum += grid[i + 1][j];
        }

        if (i < grid.length && j - 1 >= 0 && j - 1 < grid[i].length) {
            sum += grid[i][j - 1];
        }

        if (i < grid.length && j + 1 < grid[i].length) {
            sum += grid[i][j + 1];
        }

        return sum;
    }

    public int diagonalSum(int value) {
        int[] indices = getIndicesValue(grid, value);
        int i = indices[0];
        int j = indices[1];

        int sum = 0;

        if (i - 1 >= 0 && i - 1 < grid.length && j - 1 >= 0 && j - 1 < grid[i].length) {
            sum += grid[i - 1][j - 1];
        }

        if (i - 1 >= 0 && i - 1 < grid.length && j + 1 < grid[i].length) {
            sum += grid[i - 1][j + 1];
        }

        if (i + 1 < grid.length && j - 1 >= 0 && j - 1 < grid[i].length) {
            sum += grid[i + 1][j - 1];
        }

        if (i + 1 < grid.length && j + 1 < grid[i].length) {
            sum += grid[i + 1][j + 1];
        }

        return sum;
    }

    private int[] getIndicesValue(int[][] grid, int value) {
        int[] indices = new int[2];

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == value) {
                    indices[0] = i;
                    indices[1] = j;
                    break;
                }
            }
        }

        return indices;
    }
}

/**
 * Your NeighborSum object will be instantiated and called as such:
 * NeighborSum obj = new NeighborSum(grid);
 * int param_1 = obj.adjacentSum(value);
 * int param_2 = obj.diagonalSum(value);
 */