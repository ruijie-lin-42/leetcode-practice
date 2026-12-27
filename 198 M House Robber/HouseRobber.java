public class HouseRobber {

    // 有一街道的房子，抢劫犯如果连续抢了两栋挨着的房子就会被抓，问抢劫犯最多能抢多少钱
    static void main() {
        System.out.println("nums = [1,2,3,1], expected 4, actual " + rob(new int[]{1, 2, 3, 1}));
        System.out.println("nums = [2,7,9,3,1], expected 12, actual " + rob(new int[]{2, 7, 9, 3, 1}));
        System.out.println("nums = [1,1], expected 1, actual " + rob(new int[]{1, 1}));
    }

    // dp，当前这栋房子要么抢要么不抢，抢的话上一栋就不能抢，所以用i-2加上当前房子的价值，不抢的话就是i-1
    // 0ms 41mb
    public static int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[nums.length - 1];
    }

}