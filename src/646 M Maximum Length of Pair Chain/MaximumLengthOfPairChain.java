import java.util.Arrays;
import java.util.Comparator;

public class MaximumLengthOfPairChain {

    // 一组区间，规定左端点严格小于右端点，如果两个区间有第一个的右端点小于第二个的左端点即可形成chain，求最长的chain的长度
    static void main() {
        System.out.println("pairs = [[1,2],[2,3],[3,4]], expected 2, actual " + findLongestChain(new int[][]{{1, 2}, {2, 3}, {3, 4}}));
        System.out.println("pairs = [[1,2],[7,8],[4,5]], expected 3, actual " + findLongestChain(new int[][]{{1, 2}, {7, 8}, {4, 5}}));
    }

    // 秒了，根据右端点排序，结束越早越能让更多的区间塞进来，直接排序+贪心
    // 12ms beats 45.57% 46.86mb beats 16.68%
    public static int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparingInt(a -> a[1]));
        int count = 1, prev = pairs[0][1];
        for (int i = 1; i < pairs.length; i++) {
            if(pairs[i][0] > prev) {
                count++;
                prev = pairs[i][1];
            }
        }
        return count;
    }

}
