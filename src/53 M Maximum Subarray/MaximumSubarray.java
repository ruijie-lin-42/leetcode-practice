public class MaximumSubarray {

    // 找出总和最大的子数组
    static void main() {
        System.out.println("nums = [-2,1,-3,4,-1,2,1,-5,4], expected 6, actual " + maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
        System.out.println("nums = [1], expected 1, actual " + maxSubArray(new int[]{1}));
        System.out.println("nums = [5,4,-1,7,8], expected 23, actual " + maxSubArray(new int[]{5, 4, -1, 7, 8}));
    }

    // 遍历一遍，每次发现如果当前位置上前缀变成负数就直接丢掉这个前缀，这种算法下每个部分都一定以某个正数开头，因此如果每个部分的前缀是负数那就一定是拖后腿的
    // 1ms 76mb
    public static int maxSubArray(int[] nums) {
        int max = nums[0], current = nums[0];
        for (int i = 1; i < nums.length; i++) {
            current = Math.max(nums[i] + current, nums[i]);
            max = Math.max(current, max);
        }
        return max;
    }

}
