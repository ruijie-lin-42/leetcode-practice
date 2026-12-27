import java.util.Arrays;
import java.util.PriorityQueue;

public class KClosestPointsToOrigin {

    // 给出笛卡尔平面上的若干个点，找出k个距离原点最近的点
    static void main() {
        System.out.println("points = [[1,3],[-2,2]], k = 1, expected [[-2,2]], actual " + Arrays.deepToString(kClosest(new int[][]{{1, 3}, {-2, 2}}, 1)));
        System.out.println("points = [[3,3],[5,-1],[-2,4]], k = 2, expected [[3,3],[-2,4]], actual " + Arrays.deepToString(kClosest(new int[][]{{3, 3}, {5, -1}, {-2, 4}}, 2)));
    }

    // 数据结构解决
    // 42ms 50mb
    public static int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            double res = Math.sqrt( Math.pow(a[0], 2) + Math.pow(a[1], 2) ) - Math.sqrt( Math.pow(b[0], 2) + Math.pow(b[1], 2) );
            return res > 0 ? 1 : -1;
        });
        for (int[] point : points) {
            pq.offer(point);
        }
        int[][] res = new int[k][2];
        for (int i = 0; i < k; i++) {
            res[i] = pq.poll();
        }
        return res;
    }

}
