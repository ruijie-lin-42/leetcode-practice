public class MinimumPathSum {

    // 给一个二维网格，每个格子储存的数字代表走这一步需要的花费，求从左上角到右下角最少花费
    static void main() {
        System.out.println("grid = [[1,3,1],[1,5,1],[4,2,1]], expected 7, actual " + minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}));
        System.out.println("grid = [[1,2,3],[4,5,6]], expected 12, actual " + minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}));
        System.out.println("grid = [[1,2],[1,1]], expected 3, actual " + minPathSum(new int[][]{{1, 2}, {1, 1}}));
    }

    // dp秒了
    // 4ms beats 68.82% 49.97mb beats 89.42%
    public static int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        int sum = 0;
        for (int i = 0; i < grid[0].length; i++) {
            sum += grid[0][i];
            dp[0][i] = sum;
        }
        sum = grid[0][0];
        for (int i = 1; i < grid.length; i++) {
            sum += grid[i][0];
            dp[i][0] = sum;
        }
        for (int row = 1; row < grid.length; row++) {
            for (int col = 1; col < grid[0].length; col++) {
                dp[row][col] = Math.min(dp[row - 1][col], dp[row][col - 1]) + grid[row][col];
            }
        }
        return dp[grid.length - 1][grid[0].length - 1];
    }

}
