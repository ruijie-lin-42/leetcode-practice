import java.util.Arrays;

public class SortColors {

    // 给定一个数组，里面的每个数字分别表示为：0为红色，1为白色，2为蓝色，要求在数组中按红-白-蓝的顺序排列每个数字所代表的颜色
    // 说白了就是把数组中的数字按顺序排列
    static void main() {
        int[] nums = new int[]{2, 0, 2, 1, 1, 0};
        sortColors(nums);
        System.out.println(Arrays.toString(nums));
    }

    // Java特有的简单解法，时间换空间
    public static void sortEasy(int[] nums) {
        Arrays.sort(nums);
    }

    // 正经解法，记录两个指针分别指向0和1的下一位（即如果检查到0或者1应该在什么位置插入），然后遍历一遍
    // 遍历过程中如果遇到2则不需要进行任何操作，因为我们遍历的位置一定是最后一位；遍历到1的时候交换遍历到的1和指向排序好的1的下一位的2即可
    // 如果遍历到0，有两种情况：和1交换与和2交换；和2交换则交换遍历到的0和指向排序好的0的下一位的2即可，因为此时必然不会有任何1在中间；
    //  和1交换的时候，此时会发生把1交换到2后面的情况，类似 1 2 0 -> 0 2 1，因此需要再进行一次1和2的交换（如上所述），注意此时指向1的下一位指针
    //  并没有移动，因此需要在交换1和2之后在进行指向1的下一位的指针的移动
    // 0ms beats 100% 43.5mb beats 43.63-61.04%
    public static void sortColors(int[] nums) {
        if (nums.length == 0 || nums.length == 1) return;
        int a = 0, b = 0, temp;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                temp = nums[a];
                nums[a] = nums[i];
                nums[i] = temp;
                a++;
                if(temp == 1){
                    temp = nums[b];
                    nums[b] = nums[i];
                    nums[i] = temp;
                }
                b++;
            } else if (nums[i] == 1) {
                temp = nums[b];
                nums[b] = nums[i];
                nums[i] = temp;
                b++;
            }
            System.out.println(Arrays.toString(nums));
            System.out.println(i + " " + a + " " + b + " ");
        }
    }

}