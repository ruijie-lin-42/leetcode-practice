import java.util.*;

public class ThreeSum {

    // 给一个数组，找出其中所有且不重复的 所有数字之和等于0的三元组
    // 例如，[1,0,-1]算，如果后面找出[-1，0，1]就是重复
    static void main() {
        System.out.println("nums=[-1,0,1,2,-1,-4], expected: [[-1,-1,2],[-1,0,1]], actual: " + threeSum(new int[]{-1, 0, 1, 2, -1, 4}));
        System.out.println("nums=[0,1,1], expected: [], actual: " + threeSum(new int[]{0, 1, 1}));
        System.out.println("nums=[0,0,0], expected: [[0,0,0]], actual: " + threeSum(new int[]{0, 0, 0}));
        System.out.println("nums=[0,0,0,0], expected: [[0,0,0]], actual: " + threeSum(new int[]{0, 0, 0, 0}));
    }

    // 先排序
    // 从左往右，依次确定第一个数(nums[i])，然后对于第一个数右边的数进行左右指针算法
    // 就是左指针指向起始，右指针指向末尾，如果三数之和大了就需要往左移动右指针，小了就需要往右移动左指针，如果等于0就直接把这个组合加进去
    // 找到一个组合之后需要继续找，因为可能存在第一个数对应多个不同第二和第三个数的解，这里是递增左指针到下一个不等于当前指向的数的数
    // 对于第一个数，由于排序过了因此如果第一个数已经大于0了那么第二和第三个数一定也大于0（因为大于第一个数），因此三个数加起来不可能为0，之后也不会有解了，直接返回
    // 如果第一个数发现和上一个找的第一个数一模一样，则直接跳过，因为一定会找到相同的解
    // 时间复杂度是排序O(n log n)，搜索是O(n^2)，因此整个算法的时间复杂度是O(n^2)，空间复杂度O(1)（不考虑排序算法的空间复杂度）
    // 27ms beats 98.79% 59.28mb beats 45.11%
    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        int left, right, sum;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) return result;
            if (i > 0 && nums[i - 1] == nums[i]) continue;
            left = i + 1;
            right = nums.length - 1;
            while (left < right) {
                sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    do left++;
                    while (left < right && nums[left] == nums[left - 1]);
                } else if (sum < 0) left++;
                else right--;
            }
        }
        return result;
    }

}