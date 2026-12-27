import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class NonOverlappingIntervals {

    // 给一个intervals，里面每一个数组都是一个区间，数要去掉多少个区间使得不存在重复的区间，保证去除的区间数量最小
    static void main() {
        System.out.println("intervals = [[1,2],[2,3],[3,4],[1,3]], expected 1, actual " +
                eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}));
        System.out.println("intervals = [[1,2],[1,2],[1,2]], expected 2, actual " +
                eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}}));
        System.out.println("intervals = [[1,2],[2,3]], expected 0, actual " +
                eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}}));
        System.out.println("intervals = [[1,100],[11,22],[1,11],[2,12]], expected 2, actual " +
                eraseOverlapIntervals(new int[][]{{1, 100}, {11, 22}, {1, 11}, {2, 12}}));
        System.out.println("intervals = [[-52,31],[-73,-26],[82,97],[-65,-11],[-62,-49],[95,99],[58,95],[-31,49],[66,98],[-63,2],[30,47],[-40,-26]], " +
                "expected 7, actual " +
                eraseOverlapIntervals(new int[][]{{-52, 31}, {-73, -26}, {82, 97}, {-65, -11}, {-62, -49}, {95, 99}, {58, 95}, {-31, 49}, {66, 98}, {-63, 2}, {30, 47}, {-40, -26}}));
    }

    // 直接按区间结尾排序，贪心去掉所有和前一个重叠的区间
    // 50ms 115mb
    public static int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[1]));
        int prevEnd = intervals[0][1], count = 0;
        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] < prevEnd) count++;
            else prevEnd = intervals[i][1];
        }
        return count;
    }

    // 傻逼算法，参考56
    // 65ms 115mb
    public static int eraseOverlapIntervalsShaBi(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] < result.getLast()[1] && intervals[i][1] < result.getLast()[1]){
                result.set(result.size() - 1, intervals[i]);
            }else if (intervals[i][0] >= result.getLast()[1]) {
                result.add(intervals[i]);
            }
        }
        return intervals.length - result.size();
    }

}
