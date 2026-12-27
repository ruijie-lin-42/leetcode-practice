import java.util.HashMap;
import java.util.Map;

public class LongestPalindrome {
    public static void main(String[] args){
        String s = "abccccdd";
        System.out.println(longestPalindrome(s));
    }
    public static int longestPalindrome(String s) {
        if(s.isEmpty()){
            return 0;
        }
        Map<Character, Integer> freq = new HashMap<>();
        for (int idx = 0; idx < s.length(); idx++) {
            char c = s.charAt(idx);
            freq.put(c, freq.containsKey(c) ? freq.get(c) + 1 : 1);
        }
        boolean single = false;
        int length = 0;
        int count = 0;
        for(Map.Entry<Character,Integer> entry : freq.entrySet()){
            count = entry.getValue();
            System.out.println(entry.getKey() + " " + count);
            if(count % 2 == 0){
                length += count;
            }else{
                if(!single){
                    single = true;
                    length += 1;
                }
                length += count - 1;
            }
        }
        return length;
    }
}