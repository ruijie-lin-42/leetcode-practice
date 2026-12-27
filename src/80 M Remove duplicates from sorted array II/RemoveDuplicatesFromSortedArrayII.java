import java.util.Arrays;

public class RemoveDuplicatesFromSortedArrayII {

    // 注：该题目的I为26题
    // 和I一样，给一个严格按升序排列的数组，原地去除其中重复的元素，返回k使得前k个元素满足“不重复”的要求
    // 注意在I中，不重复是严格不重复，即数组中一个元素不能存在两次，但是在本题中把不重复改成在数组中存在不多于两次
    // 换句话说就是修改数组，使得其前k个元素里每个独立的元素存在不超过两次，返回k
    static void main() {
        int[] nums1 = new int[]{1, 1, 1, 2, 2, 3};
        int[] nums2 = new int[]{0, 0, 1, 1, 1, 1, 2, 3, 3};
        System.out.println("[1,1,1,2,2,3], expected k = 5, actual: " + removeDuplicates(nums1) +
                " final array: " + Arrays.toString(nums1));
        System.out.println("[0,0,1,1,1,1,2,3,3], expected k = 7, actual: " + removeDuplicates(nums2) +
                " final array: " + Arrays.toString(nums2));
    }

    // 和I一样，用两个指针，前面的指针和后面的指针如果相同则判断当前元素出现次数，如果已经出现两次（count=1）则后面的指针继续走，直到遇见不同的元素，
    //  但是如果只出现了一次，则把前指针的下一位改成后指针指向的数，然后递增两个指针，并且增加count技术
    // 如果前后指针指向的数不同，则和上一行一样的逻辑移动数字，然后重置count
    // 0ms beats 100% 48.7mb beats 15.08-90.87%
    public static int removeDuplicates(int[] nums) {
        int first = 0, second = 1;
        byte count = 0;
        while (second < nums.length) {
            if (nums[first] == nums[second]) {
                if (count == 0) {
                    count++;
                    nums[++first] = nums[second++];
                } else {
                    second++;
                }
            } else {
                nums[++first] = nums[second++];
                count = 0;
            }
        }
        return first + 1;
    }

}