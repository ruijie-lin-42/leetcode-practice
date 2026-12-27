import java.util.function.IntUnaryOperator;

public class ReverseInteger {

    // 给一个整数，将其位数反转，例如给123返回321，给-123返回-321，如果反转之后超出32位int返回0
    static void main() {
        System.out.println(reverse(-123));
    }

    // 循环，每次取模加到10*result上，进行预检，如果发现超出32位int返回则直接返回0
    // 1ms beats 99.98% 42.7mb beats 26.86-46.24%
    public static int reverse(int x) {
        if (x >= -9 && x <= 9) return x;
        int result = 0, digit;
        while (x != 0) {
            digit = x % 10;
            if (result > Integer.MAX_VALUE / 10
                    || (result == Integer.MAX_VALUE / 10 && digit > 7)) return 0;
            if (result < Integer.MIN_VALUE / 10
                    || (result == Integer.MIN_VALUE / 10 && digit < -8)) return 0;
            result = result * 10 + x % 10;
            x /= 10;
            System.out.println(x + " " + result);
        }
        return result;
    }
}