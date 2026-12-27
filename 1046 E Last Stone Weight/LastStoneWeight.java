import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class LastStoneWeight {

    // 有若干个石头，每轮最大的两个石头相撞，小的阵亡大的生命值（重量）减去小的，如果两者一样就是两边都阵亡
    // 问最后赢家是谁
    static void main() {
        System.out.println("stones = [2,7,4,1,8,1], expected 1, actual " + lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}));
        System.out.println("stones = [1], expected 1, actual " + lastStoneWeight(new int[]{1}));
    }

    // 直接优先队列秒了
    // 1ms 42mb
    public static int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> s = new PriorityQueue<>(Comparator.reverseOrder());
        for (int st : stones){
            s.offer(st);
        }
        while(s.size() > 1){
            int x = s.poll();
            int y = s.poll();
            s.offer(x > y ? x - y : y - x);
        }
        if(s.isEmpty()) return 0;
        return s.poll();
    }

}