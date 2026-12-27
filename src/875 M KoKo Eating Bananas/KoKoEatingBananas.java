import java.util.Arrays;

public class KoKoEatingBananas {

    // KoKo喜欢吃香蕉，然后每个小时能吃k个香蕉，一共给h个小时，问在多久内能吧香蕉吃完
    // 如果当前小时已经吧pile的香蕉吃完了但是还不到k根香蕉，那么直接离开剩下的不算
    static void main() {
        System.out.println("piles = [3,6,7,11], h = 8, expected 4, actual " + minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
        System.out.println("piles = [30,11,23,4,20], h = 5, expected 30, actual " + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));
        System.out.println("piles = [30,11,23,4,20], h = 6, expected 23, actual " + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));
        System.out.println("piles = [312884470], h = 968709470 expected ?, actual " + minEatingSpeed(new int[]{312884470}, 968709470));
        System.out.println("piles = [805306368,805306368,805306368], h = 1000000000 expected 3, actual " + minEatingSpeed(new int[]{805306368, 805306368, 805306368}, 1000000000));
    }

    // 二分查找，范围是从1到piles最大值，不断找那个能吃完的值
    // 这里其实应该不太对，上面最后一个测试案例答案刚好是mid+1，应该计算是否能吃完而非每小时吃k根香蕉是否总用时等于h
    public static int minEatingSpeed(int[] piles, int h) {
        Arrays.sort(piles);
        System.out.println(Arrays.toString(piles));
        int left = 1, right = piles[piles.length - 1], mid = (left + right) / 2, midIdx = 0;
        long hours = 0;
        while (left <= right) {
            hours = 0;
            midIdx = piles.length;
            for (int i = piles.length - 1; i >= 0 && piles[i] > mid; i--) {
                hours += Math.ceilDiv(piles[i], mid);
                midIdx = i;
            }
            hours += midIdx;
            if (hours > h) left = mid + 1;
            else right = mid - 1;
            mid = (left + right) / 2;
        }
        return mid + 1;
    }

}
