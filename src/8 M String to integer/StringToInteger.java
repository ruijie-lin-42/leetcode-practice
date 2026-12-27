public class StringToInteger {

    // 把字符串转换成int，如果超出范围就直接返回int的最大/最小值，取决于是否有负号
    static void main() {
        System.out.println(myAtoi("2147483646"));
    }

    // 反正就是遍历一遍，用sn（start，negative）作为是否是字符串开头（可处理空白字符或者负号正号）/负数的标记，为两位二进制数进行位运算
    // 然后逻辑就简单了
    // 1ms beats 100% 43.91mb beats 25-95%不等
    public static int myAtoi(String s) {
        int r = 0;
        byte sn = 0b00;
        char c;
        for (int i = 0; i < s.length(); i++) {
            c = s.charAt(i);
            if (c == ' ') {
                if ((sn & 0b10) == 0) {
                    continue;
                } else {
                    break;
                }
            } else if (c == '-' || c == '+') {
                if ((sn & 0b11) == 0) {
                    sn = (byte) (sn | (c == '-' ? 0b11 : 0b10));
                } else {
                    break;
                }
            } else if (c >= '0' && c <= '9') {
                if (r > Integer.MAX_VALUE / 10) {
                    return (sn & 0b01) == 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                sn = (byte) (sn | 0b10);
                r *= 10;
                r += (c - 48);
                if (r < 0) {
                    return (sn & 0b01) == 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
            } else {
                break;
            }
        }
        return (sn & 0b01) == 0 ? r : ~r + 1;
    }

}