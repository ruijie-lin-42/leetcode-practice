public class RemoveKDigits {

    // 给一个字符串，字符串保证表示一个数字，然后给一个k，从字符串中去掉k个数字，使其得到的结果最小，求这个最小结果
    static void main() {
        System.out.println("num=\"1432219\", k=3, expected: \"1219\", actual: \"" + removeKDigits("1432219", 3) + "\"");
        System.out.println("num=\"10200\", k=1, expected: \"200\", actual: \"" + removeKDigits("10200", 1) + "\"");
        System.out.println("num=\"10\", k=2, expected: \"0\", actual: \"" + removeKDigits("10", 2) + "\"");
        System.out.println("num=\"10\", k=1, expected: \"0\", actual: \"" + removeKDigits("10", 1) + "\"");
        System.out.println("num=\"112\", k=1, expected: \"11\", actual: \"" + removeKDigits("112", 1) + "\"");
        System.out.println("num=\"112\", k=2, expected: \"1\", actual: \"" + removeKDigits("112", 2) + "\"");
        System.out.println("num=\"10001\", k=1, expected: \"1\", actual: \"" + removeKDigits("10001", 1) + "\"");
        System.out.println("num=\"12345\", k=2, expected: \"123\", actual: \"" + removeKDigits("12345", 2) + "\"");
        System.out.println("num=\"33526221184202197273\", k=19, expected: \"0\", actual: \"" + removeKDigits("33526221184202197273", 19) + "\"");
        System.out.println("num=\"1173\", k=2, expected: \"11\", actual: \"" + removeKDigits("1173", 2) + "\"");
    }

    // 用栈，从左往右遍历给的字符串，如果栈为空则加入当前数字，否则判断当前删除数字的次数是否到达上限
    // 如果未达到上限，循环判断栈顶元素是否大于当前数字，如果是的话栈顶数字没理由要留，因此踢掉栈顶，然后循环，直到栈顶数字小于当前数字或者删除数字次数用尽
    // 然后直接把当前数字加进去
    // 如果发现已经遍历完了字符串但是还有删除数字的次数，则说明当前的栈一定是从左往右单调升序排列的数字，因此直接从后往前删除数字即可（例如 1234 -> 123）
    // 最后需要去掉所有的前导零
    // 10ms beats 86.59% 46.58mb beats 79.86%
    public static String removeKDigits(String num, int k) {
        if (num.length() == k) return "0";
        StringBuilder sb = new StringBuilder();
        int counter = 0;
        for (int i = 0; i < num.length(); i++) {
            if (sb.isEmpty())
                sb.append(num.charAt(i));
            else if (counter < k) {
                while (!sb.isEmpty() && counter < k && num.charAt(i) < sb.charAt(sb.length() - 1)) {
                    sb.deleteCharAt(sb.length() - 1);
                    counter++;
                }
                sb.append(num.charAt(i));
            } else {
                sb.append(num.charAt(i));
            }
        }
        while (counter < k) {
            sb.deleteCharAt(sb.length() - 1);
            counter++;
        }
        while (sb.charAt(0) == '0' && sb.length() > 1) {
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }

    // 傻逼算法，吃大粪去吧
//    public static String removeKDigits(String num, int k) {
//        if (num.length() == k) return "0";
//        StringBuilder sb = new StringBuilder(num);
//        int delete;
//        for (int i = 0; i < k; i++) {
//            if (sb.charAt(0) > sb.charAt(1))
//                delete = 0;
//            else if (sb.charAt(0) < sb.charAt(1))
//                delete = 1;
//            else {
//                delete = 0;
//                while (delete < sb.length() - 1 && sb.charAt(delete) == sb.charAt(delete + 1))
//                    delete++;
//                if (delete + 1 < sb.length()) delete++;
//            }
//            System.out.println("first delete: " + delete);
//            for (int j = 0; j < k && delete + k - j < sb.length(); j++) {
//                if (sb.charAt(delete) < sb.charAt(delete + 1)) delete++;
//            }
//            System.out.println("before: " + sb + " delete: " + delete);
//            sb.deleteCharAt(delete);
//            System.out.println("after: " + sb);
//        }
//        while (sb.charAt(0) == '0' && sb.length() > 1) {
//            sb.deleteCharAt(0);
//        }
//        return sb.toString();
//    }

}