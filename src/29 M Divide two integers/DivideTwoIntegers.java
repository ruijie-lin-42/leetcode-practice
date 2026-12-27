public class DivideTwoIntegers {

    static void main() {
        System.out.println(divide(Integer.MIN_VALUE, 2));
    }

    public static int divide(int dividend, int divisor) {
        System.out.println("dividend + divisor: " + dividend + " " + divisor);
        System.out.println("abs dividend + divisor: " + Math.abs(dividend) + " " + Math.abs(divisor));
        if (dividend == divisor) return 1;
        if (dividend == ~divisor + 1) return -1;
        if (dividend == 0) return 0;
        if (divisor == 1) return dividend;
        if (divisor == -1) return dividend == Integer.MIN_VALUE ? Integer.MAX_VALUE : ~dividend + 1;
        boolean n = (dividend ^ divisor) < 0;
        long di = Math.abs(dividend), dr = Math.abs(divisor);
        if((dr << 1) > di) return dr < di ? 1 : 0;
        int r = 1;
        System.out.println("di + dr: " + di + " " + dr);
        while (dr <= di) {
            System.out.println("dr << 1: " + (dr << 1));
            System.out.println("r: " + r);
            if ((dr << 1) == di) return (n ? -1 : 1) * (r << 1);
            if ((dr << 1) > di) return (n ? -1 : 1) * (r + divide((int) (di - dr), Math.abs(divisor)));
            dr <<= 1;
            r <<= 1;
        }
        return n ? -r : r;
    }
}
