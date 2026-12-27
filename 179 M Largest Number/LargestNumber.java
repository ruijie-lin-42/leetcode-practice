import java.util.Arrays;

public class LargestNumber {

    // 给一个数字数组，尝试把其中所有数字都拼接成一个字符串，使这个字符串的结果是最大的
    static void main() {
        System.out.println("nums=[10,2], expected: \"210\", actual: \"" + largestNumber(new int[]{10, 2}) + "\"");
        System.out.println("nums=[3,30,34,5,9], expected: \"9534330\", actual: \"" + largestNumber(new int[]{3, 30, 34, 5, 9}) + "\"");
        System.out.println("nums=[0,0], expected: \"0\", actual: \"" + largestNumber(new int[]{0, 0}) + "\"");
    }

    // 把所有数字转换成字符串储存起来，自定义一个comparator然后直接用内置的sort，最后拼接起来
    // 6ms beats 93.47% 45.01mb beats 44.89%
    public static String largestNumber(int[] nums) {
        String[] str = new String[nums.length];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nums.length; i++) {
            str[i] = Integer.toString(nums[i]);
        }
        Arrays.sort(str, (s1, s2) -> (s2 + s1).compareTo(s1 + s2));
        for (String s : str) {
            sb.append(s);
        }
        if (sb.charAt(0) == '0') return "0";
        return sb.toString();
    }

}