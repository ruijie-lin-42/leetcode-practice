public class ValidPalindrome {

    // 给一个字符串，判断是不是palindrome
    // palindrome指的是字符串中除去所有非数字和字母的字符，转换成小写，正读反读全都一样
    static void main() {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));
        System.out.println(isPalindrome("race a car"));
        System.out.println(isPalindrome(" "));
        System.out.println(isPalindrome("0P"));
    }

    // 头尾指针循环遍历判断指向的字符是否是同一个
    // 2ms beats 99.29% 43.63mb beats 99.49%
    public static boolean isPalindrome(String s) {
        if (s.isEmpty()) return true;
        int f = 0, l = s.length() - 1;
        char fc, lc;
        while (f <= l) {
            fc = s.charAt(f);
            lc = s.charAt(l);
            if (!Character.isLetterOrDigit(fc)) {
                f++;
            } else if (!Character.isLetterOrDigit(lc)) {
                l--;
            } else {
                if (Character.toLowerCase(fc) != Character.toLowerCase(lc)) return false;
                f++;
                l--;
            }
        }
        return true;
    }
}