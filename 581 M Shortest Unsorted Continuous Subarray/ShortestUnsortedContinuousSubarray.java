import java.awt.image.CropImageFilter;
import java.util.Arrays;

public class ShortestUnsortedContinuousSubarray {

    // 给一个数组，求这个数组中最小的子数组，使得按升序排列这个子数组能让整个数组都变得升序排列
    static void main() {
        System.out.println("nums=[2,6,4,8,10,9,15], expected: 5, actual: " + findUnsortedSubarray(new int[]{2, 6, 4, 8, 10, 9, 15}));
        System.out.println("nums=[1,2,3,4], expected: 0, actual: " + findUnsortedSubarray(new int[]{1, 2, 3, 4}));
        System.out.println("nums=[1], expected: 0, actual: " + findUnsortedSubarray(new int[]{1}));
        System.out.println("nums=[1,2,3,3,3], expected: 0, actual: " + findUnsortedSubarray(new int[]{1, 2, 3, 3, 3}));
        System.out.println("nums=[1,3,2,2,2], expected: 4, actual: " + findUnsortedSubarray(new int[]{1, 3, 2, 2, 2}));
        System.out.println("nums=[5,4,3,2,1], expected: 5, actual: " + findUnsortedSubarray(new int[]{5, 4, 3, 2, 1}));
    }

    // 记录左边界和右边界，分别由当前最小值和当前最大值判断
    // 从左往右扫描，如果当前数字大于最大值说明正常，反之说明不正常，即顺序相反需要进行排列，因此把右边界订到当前位置
    // 从右往左扫描，如果当前数字小于最小值说明正常，繁殖说明不正常，即顺序相反需要进行排列，因此把左边界订到当前位置
    // 最后直接计算右边界-左边界+1即可
    // 0ms beats 100% 46.96mb beats 92.22%
    public static int findUnsortedSubarray(int[] nums) {
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE, lb = 0, rb = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] >= max) max = nums[i];
            else rb = i;
        }
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] <= min) min = nums[i];
            else lb = i;
        }
        return rb - lb + 1;
    }


}
