public class LongestIncreasingSubsequence {

    // 给一个数组，找出最长子序列的长度
    static void main() {
        System.out.println("nums = [10,9,2,5,3,7,101,18], expected 4, actual " + lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));
        System.out.println("nums = [0,1,0,3,2,3], expected 4, actual " + lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));
        System.out.println("nums = [7,7,7,7,7,7,7], expected 1, actual " + lengthOfLIS(new int[]{7, 7, 7, 7, 7, 7, 7}));
        System.out.println("nums = [1,3,6,7,9,4,10,5,6], expected 6, actual " + lengthOfLIS(new int[]{1, 3, 6, 7, 9, 4, 10, 5, 6}));
    }

    // 贪心+二分，时间复杂度0(n log n)，主要就是用一个数组保存至今为止最长子序列，每次在这个子序列里找第一个大于等于当前元素的元素并替换
    // 贪心的思路就类似435无重复区间那道题，末尾元素越小后面能接的东西就越多，二分只是因为这个数组是严格升序排列的能更快找到这个目标元素
    // 那有人要问了哎替换非末尾元素也不会改变长度我们为什么不只替换末尾元素（我两分钟之前也是这么问claude老师的）
    // 因为替换前面的元素可以给替换末尾元素做铺垫，例如[10,20,1,2,3]，数组中存在[10,20]的时候如果不用1和2分别换掉10和20的话3会看到第一个大于等于它的是10不是末尾元素就没法加到数组后面
    // 3ms beats 98。61% 45.74mb beats 43.13%
    public static int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int length = 1;
        dp[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int left = 0, right = length, mid;
            while (left < right) {
                mid = left + (right - left) / 2;
                if (dp[mid] < nums[i]) left = mid + 1;
                else right = mid;
            }
            dp[left] = nums[i];
            if(left == length) length++;
        }
        return length;
    }

    // dp解，时间复杂度O(n^2)，参考673
    // 46ms beats 40.75% 45.99mb beats 29.90%
    public static int lengthOfLISDP(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = 1;
        for (int i = 1; i < dp.length; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < dp.length; i++) {
            max = Math.max(max, dp[i]);
        }
        return max;
    }

}
