import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

    // 给一个字符串，找到这个字符串中最长的不包含重复字符的子字符串
    static void main() {
        System.out.println(lengthOfLongestSubstring("pwwkew"));
    }

    // 滑动窗口，就是两个指针分别指向窗口的左边和右边，右指针进行遍历，每次遍历到下一个字符检查这个字符是否已经被找到过（即存在于现暂定的最长子字符串
    //  中，用hashset检查），如果不存在则继续往下遍历，存在就删除并移动左指针然后把右指针指向的字符添加进set中，最后每次移动右指针更新目前为止遇
    //  到过的最长的符合要求的子字符串的长度
    // 不是哥们上面说的啥，滑动窗口没错，如果右指针在遍历的时候遇到重复字符，循环从set中移除左指针指向的字符（此时不移动右指针）直到set中不存在重复
    //  的字符或者左右指针相遇，然后继续右指针遍历
    // 6ms beats 70.19% 46.52mb beats 15-55%
    public static int lengthOfLongestSubstring(String s) {
        int l = 0, max = 0;
        Set<Character> set = new HashSet<>();
        for (int r = 0; r < s.length(); r++) {
            while (set.contains(s.charAt(r))) {
                set.remove(s.charAt(l++));
            }
            set.add(s.charAt(r));
            max = Math.max(max, r - l + 1);
        }
        return max;
    }

}