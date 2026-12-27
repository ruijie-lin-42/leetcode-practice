import java.util.HashMap;
import java.util.Map;

public class SubarraySumEqualsK {

    // 给一个数组，找出所有和等于指定k的连续子数组的数量
    static void main() {
        System.out.println("nums = [1,1,1], k = 2, expected 2, actual " + subarraySum(new int[]{1, 1, 1}, 2));
        System.out.println("nums = [1,2,3], k = 3, expected 2, actual " + subarraySum(new int[]{1, 2, 3}, 3));
        System.out.println("nums = [-1,-1,1], k = 0, expected 1, actual " + subarraySum(new int[]{-1, -1, 1}, 0));
        System.out.println("nums = [1,-1,0], k = 0, expected 3, actual " + subarraySum(new int[]{1, -1, 0}, 0));
    }

    public static int subarraySum(int[] nums, int k){
        Map<Integer, Integer> freq = new HashMap<>();
        freq.put(0, 1);
        int sum = 0, res = 0;
        for (int num : nums){
            sum += num;
            res += freq.getOrDefault(sum - k, 0);
            freq.merge(sum, 1, Integer::sum);
        }
        return res;
    }

    // 不能用滑动窗口，可能出现负数，数组不单调
    // 遍历数组，至今为止所有元素的和看成两个部分，一个是前缀和，一个是子数组和，如果子数组和等于k那么就相当于是说存在某个前缀和使得前缀和+k等于sum
    // 如果该前缀和不存在，那么不存在此类子数组使得其中元素之和等于k
    // 然后累加符合条件的前缀和计数就行了
    // 21ms 48mb
//    public static int subarraySum(int[] nums, int k) {
//        Map<Integer, Integer> freq = new HashMap<>();
//        freq.put(0, 1);
//        int sum = 0, res = 0;
//        for(int num : nums){
//            sum += num;
//            res += freq.getOrDefault(sum - k, 0);
//            freq.merge(sum, 1, Integer::sum); // 相当于freq.put(sum, freq.getOrDefault(sum, 0) + 1);
//        }
//        return res;
//    }

}
