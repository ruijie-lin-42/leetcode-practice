import java.util.HashMap;
import java.util.Map;

public class ReorganizeString {

    static void main() {
        System.out.println("s=\"aab\", expected: \"aba\", actual: \"" + reorganizeString("aab") + "\"");
        System.out.println("s=\"aaab\", expected: \"\", actual: \"" + reorganizeString("aaab") + "\"");
        System.out.println("s=\"abcdeee\", expected: \"aebeced\", actual: \"" + reorganizeString("abcdeee") + "\"");
    }

    public static String reorganizeString(String s) {
        StringBuilder sb = new StringBuilder();
        int[] freq = new int[26];
        int temp, zeroIdx = 0;
        boolean done = true;
        for (int i = 0; i < s.length(); i++) {
            temp = ++freq[s.charAt(i) - 'a'];
            if (temp > Math.ceilDiv(s.length(), 2)) return "";
            if (temp > 1 && (
                    (i != 0 && s.charAt(i - 1) == s.charAt(i)) || (i != s.length() - 1 && s.charAt(i + 1) == s.charAt(i))
            ))
                done = false;
        }
        if (done) return s;
//        for (int i = 0; i < s.length(); i++) {
//            if(sb.isEmpty()) {
//                sb.append(s.charAt(i));
//            }    else {
//                while ((zeroIdx = sb.indexOf("0", zeroIdx)) != -1) {
//                    if (sb.charAt(zeroIdx - 1) != s.charAt(i) && sb.charAt(zeroIdx + 1) != s.charAt(i)) {
//                        sb.replace(zeroIdx, zeroIdx + 1, s.substring(i, i + 1));
//                        break;
//                    } else {
//                        zeroIdx++;
//                    }
//                }
//                if (zeroIdx == -1) {
//                    sb.append('0');
//                    sb.append(s.charAt(i));
//                }
//            }
//        }
        return sb.toString();
    }

}
