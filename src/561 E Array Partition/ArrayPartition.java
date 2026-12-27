import java.util.Arrays;

public class ArrayPartition {

    // 给一个数组，保证其长度为偶数，将其分割成n个二元组，使每一个二元组中最小的数加起来的数最大
    static void main() {
        System.out.println("nums=[1,4,3,2], expected: 4, actual: " + arrayPartition(new int[]{1, 4, 3, 2}));
        System.out.println("nums=[6,2,6,5,1,2], expected: 9, actual: " + arrayPartition(new int[]{6, 2, 6, 5, 1, 2}));
    }

    // 其实思路很简单，就是我们要尽可能让每一个二元组中的最小值大，也就是说越大的数要和越大的数匹配
    // 例如1432的例子，3要匹配4，剩下1要匹配2，结果就是1+3=4；如果让1和4匹配2和3匹配最大结果就会是1+2=3
    // 因此直接排序，然后每次选小的那个计算总和即可，时间复杂度是O(n log n）（排序），不过leetcode不知道发什么疯运行时间17ms
    // 17ms beats 80.02% 49.71mb beats 35.21%
    public static int arrayPartition(int[] nums) {
        Arrays.sort(nums);
        int sum = 0;
        for (int i = 0; i < nums.length; i += 2) {
            sum += nums[i];
        }
        return sum;
    }

}