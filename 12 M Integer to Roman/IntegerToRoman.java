public class IntegerToRoman {

    // 给一个数字，转换成罗马数字
    // I    1
    // V	5
    // X	10
    // L	50
    // C	100
    // D	500
    // M	1000
    // 10的幂次最多三次，5*10^n最多一次
    // 小的放大的前面是减法，大的放小的前面是加法（IX=9,XI=11）
    static void main() {
        // leetcode和用LocalDateTime都说我的更快，放屁
        System.out.println("intToRoman");
        long start = System.nanoTime();
        for (int i = 0; i < 10_000_000; i++) {
            intToRoman(i % 3999 + 1);
        }
        long end = System.nanoTime();
        System.out.println((end - start) / 1_000_000.0);
        System.out.println("intToRomanStateMachine");
        start = System.nanoTime();
        for (int i = 0; i < 10_000_000; i++) {
            intToRoman(i % 3999 + 1);
        }
        end = System.nanoTime();
        System.out.println((end - start) / 1_000_000.0);
    }

    // 维护两个数组，遍历，每次减去integer里的值，符合条件就append
    // 随让两个数组的思路也是抄的，但是不抄一下可能真一辈子想不到
    // 3ms beats 99.88% 46.5mb beats 26.39-78.34%
    public static String intToRoman(int num) {
        int n = num;
        String[] roman = new String[]{"", "I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};
        int[] integer = new int[]{0, 1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
        StringBuilder sb = new StringBuilder();
        for (int i = integer.length - 1; i > 0; i--) {
            while (n - integer[i] >= 0) {
                sb.append(roman[i]);
                n -= integer[i];
            }
        }
        return sb.toString();
    }

    // 我一辈子都想不到用状态机，太几把牛逼了
    public static String intToRomanStateMachine(int num) {
        String M[] = {"", "M", "MM", "MMM"};
        String C[] = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
        String X[] = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
        String I[] = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        return M[num / 1000] + C[(num % 1000) / 100] + X[(num % 100) / 10] + I[num % 10];
    }
}