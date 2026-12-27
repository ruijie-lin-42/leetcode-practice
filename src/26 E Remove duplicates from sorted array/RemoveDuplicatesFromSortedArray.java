import java.util.*;

public class RemoveDuplicatesFromSortedArray {

    /**
     * 有一个排序好的包含重复元素的数组，其严格按照升序排列
     * 首先需要计算有多少个不重复的元素（k）
     * 然后会判断给的数组的前k个元素是否包含了所有不重复的元素，k之后的元素不管
     */
    static void main() {
        int[] arr = new int[]{1, 1, 2};
        System.out.println(removeDuplicates(arr));
        System.out.println(Arrays.toString(arr));
    }

    // 俩指针，前指针从索引0开始，后指针从索引1开始，后指针遍历直到碰到和前指针不同的数，则前指针索引+1且修改新索引上的数未后指针指向的数
    // 计数器从1开始
    // 1ms beats 78.20% 46.47mb beats 91.46%
    public static int removeDuplicates(int[] nums) {
        if (nums.length <= 1) {
            return nums.length;
        }
        int i = 0;
        for (int j = 1; j < nums.length; j++) {
            if (nums[i] != nums[j]) {
                nums[++i] = nums[j];
            }
        }
        return i + 1;
    }

}