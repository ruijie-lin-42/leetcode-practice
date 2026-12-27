public class SingleNumber_II {

    // 给一个数组，其中除了一个元素之外所有元素都重复三遍，要求在O(n)时间和O(1)空间内找到唯一不重复出现的数字
    static void main() {
        System.out.println("[2,2,3,2], expected 3, actual " + singleNumber(new int[]{2, 2, 3, 2}));
        System.out.println("[0,1,0,1,0,1,99], expected 99, actual " + singleNumber(new int[]{0, 1, 0, 1, 0, 1, 99}));
        System.out.println("[2,1,2,1,2,1,3], expected 3, actual " + singleNumber(new int[]{2, 1, 2, 1, 2, 1, 3}));
    }

    // 位运算，想象一下一个数字如果出现三次那么在这个数字的二进制中每一位上的1出现的次数一定是3
    // 当这个情况扩展到有多个不同数字的时候这个1出现的次数就一定是3的倍数
    // 或者说，如果此时统计32位中这个数字中所有数字的二进制在某一位上1出现的次数，那么也一定是3的倍数
    // 但是由于现在有一个数字只出现一次，因此这个只出现一次的数字的所有‘1’位上的1出现的次数一定不是3的倍数
    // 统计32位中出现1出现的次数不是3的倍数的情况，此时就可以找到唯一一个出现次数位1的数字
    // 如果出现k次，那么‘1’位的出现次数就一定是k的次数，以此类推
    // 4ms beats 65.82% 45.20mb beats 62.97%
    // 可以看到下面有两个循环，虽然是嵌套的但是由于外层循环的循环次数固定为32次，因此可以看作内层循环执行了32次，因此时间复杂度是O(32n)，仍然算作O(n)
    // 有个坑，注意bitCount的最大数限制，写的时候用的是byte测了几遍都有出现bitCount计数溢出的情况，原因是之前错误的版本是bitCount累加完最后在判断‘1’位的时候
    //  才取模的，但是数组长度有可能会大于byte的最大，也就是8位最大127，因此会出现取模之后的结果为负数，自然不等于1，会全部变成0
    static public int singleNumber(int[] nums) {
        byte bitCount;
        int result = 0;
        for (int i = 0; i < 32; i++) {
            bitCount = 0;
            for (int num : nums) {
                bitCount += (byte) ((num >> i) & 1);
                bitCount %= 3;
            }
            if (bitCount != 0) {
                result |= bitCount << i;
            }
        }
        return result;
    }

}