import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Shift2DGrid {

    static void main() {
        System.out.println(shiftGrid(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, 1));
    }

    // ?谁他妈矩阵以行为单位啊
    public static List<List<Integer>> shiftGrid(int[][] grid, int k) {
        if(grid.length == 0) return new ArrayList<>();
        List<List<Integer>> result = new LinkedList<>();
        for (int i = 0; i < grid.length; i++) {
            List<Integer> row = new LinkedList<>();
            result.add(row);
            for (int j = 0; j < grid[i].length; j++) {
                row.add(grid[i][j]);
            }
        }
        for (int i = 0; i < k; i++) {
            List<Integer> col = result.getLast();
            int last = col.removeLast();
            col.addFirst(last);
            for (int j = grid.length - 1; j > 0; j--) {
                result.set(j, result.get(j - 1));
            }
            result.removeFirst();
            result.addFirst(col);
        }
        return result;
    }
}
