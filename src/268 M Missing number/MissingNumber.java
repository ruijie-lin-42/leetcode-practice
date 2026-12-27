public class MissingNumber {

    // 给一个数组，数组长度为n，包含从0到n中缺失一个之后的所有数字，找出缺失的数字
    static void main() {
        System.out.println("gauss, expected: 2, actual: " + missingNumber(new int[]{3, 0, 1}));
        System.out.println("gauss, expected: 2, actual: " + missingNumber(new int[]{0, 1}));
        System.out.println("gauss, expected: 8, actual: " + missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));
        System.out.println("xor, expected: 2, actual: " + missingNumberXOR(new int[]{3, 0, 1}));
        System.out.println("xor, expected: 2, actual: " + missingNumberXOR(new int[]{0, 1}));
        System.out.println("xor, expected: 8, actual: " + missingNumberXOR(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));
    }

    // 高斯求和法，就是求出从0到n的所有数之和（n*(n+1)/2）（expected），然后遍历数组求出现有数组的所有数之和（actual），返回expected - actual
    // 0ms beats 100% 47.3mb beats 48.29-66.52%
    public static int missingNumber(int[] nums) {
        int expected = (nums.length) * (nums.length + 1) / 2, actual = 0;
        for (int num : nums) {
            actual += num;
        }
        return expected - actual;
    }

    // 异或法，使用了a^a=0和a^0=a的性质，就是令result=0，然后每次循环result异或等于i+1和nums[i]的异或，相当于是把整个数组和对应的索引+1的异的异或异或一遍，
    //  然后最后就只剩下一个没有遍历岛上的数字没被异或过，就相当于是这个没有异或到的数字和0异或了，所以直接返回result即可
    // 0ms beats 100% 47.5mb beats 33.00-92.41%
    public static int missingNumberXOR(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            result ^= (i + 1) ^ nums[i];
        }
        return result;
    }

}