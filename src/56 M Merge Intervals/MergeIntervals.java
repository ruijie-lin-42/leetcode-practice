import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class MergeIntervals {

    // intervals里每一行都是每一个区间，合并所有重叠的区间
    static void main() {
        System.out.println("intervals = [[1,3],[2,6],[8,10],[15,18]], expected [[1,6],[8,10],[15,18]], actual "
                + Arrays.deepToString(merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}})));
        System.out.println("intervals = [[1,4],[4,5]], expected [[1,5]], actual "
                + Arrays.deepToString(merge(new int[][]{{1, 4}, {4, 5}})));
        System.out.println("intervals = [[4,7],[1,4]], expected [[1,7]], actual "
                + Arrays.deepToString(merge(new int[][]{{4, 7}, {1, 4}})));
    }

    // 能用sort不早说
    // 11ms 48mb
    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] <= result.getLast()[1] && intervals[i][1] > result.getLast()[1]){
                result.set(result.size() - 1, new int[]{result.getLast()[0], intervals[i][1]});
            }else if(intervals[i][0] > result.getLast()[1]){
                result.add(intervals[i]);
            }
        }
        return result.toArray(new int[result.size()][]);
    }

}