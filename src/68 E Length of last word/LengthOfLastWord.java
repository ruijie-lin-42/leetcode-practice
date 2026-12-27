public class LengthOfLastWord {

    /**
     * 给定一个字符串，找到最后一个词的长度
     */
    static void main() {
        System.out.println(lengthOfLastWord("   fly me   to   the moon  "));
    }

    // 从后往前遍历，遇到第一个非空格就记录索引，继续遍历找到下一个空格记录索引，返回靠后的索引减去靠前的索引
    // 0ms beats 100% 42.86mb beats 12-84%不等
    public static int lengthOfLastWord(String s){
        int idx = s.length() - 1;
        while(idx >= 0 && (s.charAt(idx) & ~32) == 0){
            idx--;
        }
        int end = idx;
        while(idx >= 0 && (s.charAt(idx) & ~32) != 0){
            idx--;
        }
        return end - idx;
    }

    // 偷懒方法，java还是太简单了
    // 0ms beats 100% 42.94mb beats 17-69%不等
    public static int lengthOfLastWordJavaEdition(String s) {
        return s.trim().length() - s.trim().lastIndexOf(" ") - 1;
    }

}
