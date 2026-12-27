import java.util.Arrays;

public class RemoveElement {

    /**
     * 给一个nums数组和一个val变量，计算数组中元素不等于val的个数k，并在数组的前k个里移除所有等于k的值，使得数组的前k个包含该数组中所有不等于k的值
     */
    static void main() {
        int[] nums = new int[]{3,3};
        System.out.println(removeElement(nums, 5));
        System.out.println(Arrays.toString(nums));
    }

    // 俩指针，一个前一个后，前指针在发现等于val的时候后指针开始向前查找第一个不等于val的值，找到了停下来交换，直到俩指针相遇
    // 特殊处理了nums长度小于等于1的情况，以及前后指针相遇时所在的值不等于val的情况（如果j指向的值不等于val那么说明j在一开始就不等于val且没有动过，此时计数+1）
    // 0ms beats 100% 43.59mb beats 43.08%
    public static int removeElement(int[] nums, int val) {
        if (nums.length == 0) {
            return 0;
        }else if(nums.length == 1){
            return nums[0] == val ? 0 : 1;
        }
        int i = 0, j = nums.length - 1, temp;
        while (i != j) {
            if (nums[i] != val) {
                i++;
                if(i == j && nums[i] != val){
                    i++;
                    break;
                }
            } else {
                while (nums[j] == val) {
                    j--;
                    if (i == j) {
                        return i;
                    }
                }
                temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        return i;
    }
}