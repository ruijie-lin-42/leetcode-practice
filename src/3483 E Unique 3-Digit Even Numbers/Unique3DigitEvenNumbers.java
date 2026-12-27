public class Unique3DigitEvenNumbers {

    // 给一个数组，在里面分别挑选三个数组成一个三位数，使其为偶数，不能有前导零，求一共能有多少这种三位数
    static void main() {
        System.out.println("digits=[1,2,3,4], expected: 12, actual: " + totalNumbers(new int[]{1, 2, 3, 4}));
        System.out.println("digits=[0,2,2], expected: 2, actual: " + totalNumbers(new int[]{0, 2, 2}));
        System.out.println("digits=[6,6,6], expected: 1, actual: " + totalNumbers(new int[]{6, 6, 6}));
        System.out.println("digits=[1,3,5], expected: 0, actual: " + totalNumbers(new int[]{1, 3, 5}));
        System.out.println("digits=[8,8,8,8], expected: 1, actual: " + totalNumbers(new int[]{8, 8, 8, 8}));
    }

    // 列一个频率表，就是从0到9的数字出现的此时
    // 然后暴力枚举，第一个不能为0因此从1开始，最后一位必须为偶数所以每次+=2
    // 每次把当前ijk上的数字减一，减完如果频率仍然大于等于0就说明合法
    // 6ms beats 49.67% 43.57mb beats 95.57%
    // 运行时间这么长，但是时间复杂度是O(n)，空间复杂度O(1)，因为读取频率需要O(n)，下面三层循环是固定数量不随着输入的长度变化而变化
    public static int totalNumbers(int[] digits) {
        int result = 0;
        int[] freq = new int[10];
        for (int i = 0; i < digits.length; i++) {
            freq[digits[i]]++;
        }
        for (int i = 1; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                for (int k = 0; k < 10; k += 2) {
                    freq[i]--;
                    freq[j]--;
                    freq[k]--;
                    if (freq[i] >= 0 && freq[j] >= 0 && freq[k] >= 0) {
                        result++;
                    }
                    freq[i]++;
                    freq[j]++;
                    freq[k]++;
                }
            }
        }
        return result;
    }

}