class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverse(grid));
    }

    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        int count = 0;

        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {
                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j + 1 < n) {
                        dp[i][j] += Math.min(
                            dp[i + 1][j - 1],
                            Math.min(dp[i + 1][j], dp[i + 1][j + 1])
                        );
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }

    private int[][] reverse(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] result = new int[m][n];

        for (int i = 0; i < m; i++) {
            result[i] = grid[m - 1 - i].clone();
        }

        return result;
    }
}