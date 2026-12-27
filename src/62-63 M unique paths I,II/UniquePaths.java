public class UniquePaths {

    public static void main(String[] args){
        System.out.println(uniquePathsWithObstacles(new int[][]{{0,0,0},{0,1,0},{0,0,0}}));
    }

    public static int uniquePaths(int m, int n){
        if(m == 1 && n == 1){
            return 1;
        }
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(i == 0 && j == 0){
                    grid[i][j] = 1;
                }else{
                    grid[i][j] = (i - 1 < 0 ? 0 : grid[i-1][j]) + (j - 1 < 0 ? 0 : grid[i][j-1]);
                }
            }
        }
        return grid[m-1][n-1];
    }
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {
        if(obstacleGrid[0][0] == 1){
            return 0;
        } else if(obstacleGrid.length == 1 && obstacleGrid[0].length == 1){
            return 1;
        }
        int[][] grid = new int[obstacleGrid.length][obstacleGrid[0].length];
        for (int i = 0; i < obstacleGrid.length; i++) {
            for (int j = 0; j < obstacleGrid[0].length; j++) {
                if(i == 0 && j == 0){
                    grid[i][j] = 1;
                }else{
                    if(obstacleGrid[i][j] == 1){
                        grid[i][j] = 0;
                    }else{
                        grid[i][j] = (i - 1 < 0 ? 0 : grid[i-1][j]) + (j - 1 < 0 ? 0 : grid[i][j-1]);
                    }
                }
            }
        }
        return grid[obstacleGrid.length - 1][obstacleGrid[0].length - 1];
    }
}
