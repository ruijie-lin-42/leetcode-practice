public class SingleNumber_I {

    // E
    // 给一个数组，保证其中除了一个元素只出现一次之外，其余所有元素都出现两次
    // 要求在O(n）时间和O(1)空间内找到只出现一次的元素
    static void main() {
        System.out.println("[2,2,1], expected 1, actual " + singleNumber(new int[]{2, 2, 1}));
        System.out.println("[4,1,2,1,2], expected 4, actual " + singleNumber(new int[]{4, 1, 2, 1, 2}));
        System.out.println("[1], expected 1, actual " + singleNumber(new int[]{1}));
    }

    // 简单，直接遍历一遍然后让所有元素异或，结果就是只出现一次的那个数字
    // 1ms beats 99.93% 46.93mb beats 45.88%
    static public int singleNumber(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            result ^= nums[i];
        }
        return result;
    }

}