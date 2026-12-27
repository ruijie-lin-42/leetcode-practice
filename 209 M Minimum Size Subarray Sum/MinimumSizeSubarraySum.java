public class MinimumSizeSubarraySum {

    // 给一个数组，找出最短子数组，使得子数组里元素之和大于等于target
    static void main() {
        System.out.println("target = 7, nums = [2,3,1,2,4,3], expected 2, actual " + minSubArrayLen(7, new int[]{2, 3, 1, 2, 4, 3}));
        System.out.println("target = 4, nums = [1,4,4], expected 1, actual " + minSubArrayLen(4, new int[]{1, 4, 4}));
        System.out.println("target = 11, nums = [1,1,1,1,1,1,1,1], expected 0, actual " + minSubArrayLen(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1}));
    }

    // 滑动窗口，右指针往右走并累加sum，遇到sum大于等于target的就停下右指针移动左指针，左指针在保证sum大于等于target的前提下找最短的子数组
    // 2ms 68mb
    public static int minSubArrayLen(int target, int[] nums) {
        int left = 0, right = 0, sum = 0, min = Integer.MAX_VALUE;
        boolean found = false;
        while (right < nums.length) {
            sum += nums[right];
            if (sum >= target) {
                while(left <= right && sum >= target){
                    min = Math.min(min, right - left + 1);
                    sum -= nums[left];
                    left++;
                }
                found = true;
            }
            right++;
        }
        return found ? min : 0;
    }

}