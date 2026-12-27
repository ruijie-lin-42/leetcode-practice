public class SqrtX {

    // 给一个非负整数x，求x的算术平方根
    static void main() {
        System.out.println(sqrt(30));
    }

    // 想到了树但倒是没想到二分查找，就是看作0-x的数组然后用二分查找找出那个平方等于x的数
    // 1ms beats 97.64% 42.80mb beats 8-78%不等
    public static int mySqrt(int x) {
        if (x == 0 || x == 1) {
            return x;
        }
        int start = 0, end = x, mid = 0;
        long s;
        while (start <= end) {
            mid = start + (end - start) / 2;
            s = (long) mid * mid;
            if (s == x) {
                return mid;
            } else if (s < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return end;
    }

    // 傻逼算法
    public static int sqrt(int x) {
        if (x == 0 || x == 1) {
            return x;
        }
        for (int i = 0; i < x; i++) {
            if ((long) i * i == x || (long) (i + 1) * (i + 1) > x) {
                return i;
            }
        }
        return -1;
    }

}