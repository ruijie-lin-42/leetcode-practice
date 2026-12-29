import java.util.*;

public class BinarySubarraysWithSum {

    // 给一个二进制数组，找出所有和等于给定goal的连续子数组数量
    static void main() {
        System.out.println("nums = [1,0,1,0,1], goal = 2, expected 4, actual " + numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2));
        System.out.println("nums = [0,0,0,0,0], goal = 0, expected 15, actual " + numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0));

    }

    // 真阴啊，我说怎么滑动窗口怎么做怎么不对，原来要两遍滑动窗口
    // 每次滑动窗口算法会给出小于等于goal的子数组数量，所以我们计算所有小于等于goal和小于等于goal-1的结果，前者减去后者就是刚好等于goal的
    // 1ms beats 99.98% 50.46mb beats 47.73%
    public static int numSubarraysWithSum(int[] nums, int goal){
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    // 给出和小于等于goal的子数组数量
    public static int atMost(int[] nums, int goal){
        int left = 0, right = 0, sum = 0, res = 0;
        while(right < nums.length){
            sum += nums[right];
            while(sum > goal && left <= right){
                sum -= nums[left];
                left++;
            }
            res += right - left + 1; // 只需要计算当前窗口中子数组的数量，因为当前窗口保证和一定小于等于goal，后面会减去小于等于goal-1的，所以不需要统计有多少子数组刚好等于goal
            right++;
        }
        return res;
    }

    // 前缀和解，一开始没想到上面滑动窗口的正确解法所以用了前缀和，就是统计前缀和出现的频率，相信大家应该都看得懂
    // 19ms beats 44.73% 49.31mb beats 98.39%
    public static int numSubarraysWithSumPrefixSum(int[] nums, int goal) {
        Map<Integer, Integer> freq = new HashMap<>();
        int sum = 0, res = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (sum == goal) res++;
            res += freq.getOrDefault(sum - goal, 0);
            freq.merge(sum, 1, Integer::sum);
        }
        return res;
    }

}
