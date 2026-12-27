import java.util.*;

public class RottingOranges {

    // 给一个网格，每一个网格有一个腐烂或者新鲜的橘子，同时也包含若干空格
    // 腐烂的橘子每轮会感染上下左右四个方向的橘子使其腐烂，问最少需要多少轮能使所有新鲜橘子腐烂，如果无法做到返回-1
    static void main() {
        System.out.println("grid = [[2,1,1],[1,1,0],[0,1,1]], expected 4, actual " + orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}));
        System.out.println("grid = [[2,1,1],[0,1,1],[1,0,1]], expected -1, actual " + orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}));
        System.out.println("grid = [[0,2]], expected 0, actual " + orangesRotting(new int[][]{{0, 2}}));
    }

    // BFS，先把所有腐烂的橘子加进队列，每一轮处理上一轮加入的橘子，把所有腐烂的橘子上下左右加进队列并使其腐烂，计算round数量
    // 1ms 43mb
    public static int orangesRotting(int[][] grid) {
        Deque<int[]> rotten = new ArrayDeque<>();
        int fresh = 0, round = 0;
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                if (grid[row][col] == 2) rotten.offer(new int[]{row, col});
                else if (grid[row][col] == 1) fresh++;
            }
        }
        if (fresh == 0) return 0;
        if (rotten.isEmpty()) return -1;
        while (!rotten.isEmpty() && fresh > 0) {
            boolean changed = false;
            int size = rotten.size();
            for (int i = 0; i < size; i++) {
                int[] cord = rotten.poll();
                int row = cord[0], col = cord[1];
                if (row - 1 >= 0 && grid[row - 1][col] == 1) {
                    rotten.offer(new int[]{row - 1, col});
                    grid[row - 1][col] = 2;
                    fresh--;
                    changed = true;
                }
                if (row + 1 < grid.length && grid[row + 1][col] == 1) {
                    rotten.offer(new int[]{row + 1, col});
                    grid[row + 1][col] = 2;
                    fresh--;
                    changed = true;
                }
                if (col - 1 >= 0 && grid[row][col - 1] == 1) {
                    rotten.offer(new int[]{row, col - 1});
                    grid[row][col - 1] = 2;
                    fresh--;
                    changed = true;
                }
                if (col + 1 < grid[0].length && grid[row][col + 1] == 1) {
                    rotten.offer(new int[]{row, col + 1});
                    grid[row][col + 1] = 2;
                    fresh--;
                    changed = true;
                }
            }
            if (changed) round++;
        }
        return fresh > 0 ? -1 : round;
    }

}