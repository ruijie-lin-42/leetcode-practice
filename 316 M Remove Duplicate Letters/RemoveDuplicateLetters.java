import java.util.Stack;

public class RemoveDuplicateLetters {

    // 给一个字符串，从中移除掉所有的重复字符，同时保证结果字符串的大小最小（按字典顺序排列，例如abc小于bac）
    static void main() {
        System.out.println("s=\"bcabc\", expected: \"abc\", actual: \"" + removeDuplicateLetters("bcabc") + "\"");
        System.out.println("s=\"cbacdbc\", expected: \"acdb\", actual: \"" + removeDuplicateLetters("cbacdbc") + "\"");
        System.out.println("s=\"ecbacba\", expected: \"e acb\", actual: \"" + removeDuplicateLetters("ecbacba") + "\"");
    }

    // 核心是一个栈；从左到右遍历给的字符串，如果说栈是空的则直接把当前字符加进栈中，反之遵循下面的规则
    // 如果当前栈顶字符大于当前遍历到的字符，且栈顶字符后续还会出现，那么就把栈顶字符先踢出去把当前字符加进去，循环直到这个条件为假或者栈空
    // 需要贪心找到最小的字典顺序，因此发现当前遍历到的字符的字典顺序更小的时候就直接往前找到一个位置整个结果字典顺序最小，除非前一个字符必须存在
    // 找到这个位置之后把当前字符推进去然后继续往后执行这个逻辑
    // 注意如果发现在栈里已经存在过当前字符，那么无需任何判断直接跳过当前字符，因为如果栈中已经存在过当前字符那么当前字符一定在目前所能到达的最小字典顺序的我位置
    // 前半部分是在设置一个哈希表，目的是减少查找当前字符的最后出现位置以及是否出现过
    // 后半部分就是再来一个栈左手倒右手把这个栈弄成一个字符串返回，感觉也可以直接reverse，或者直接把上面那个栈用StringBuilder的形式实现，大差不差不追那几毫秒
    // 2ms beats 81.00% 44.19mb beats 19.56%
    static String removeDuplicateLetters(String s) {
        int[] lastIndex = new int[26];
        boolean[] seen = new boolean[26];
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (stack.isEmpty()) {
                stack.push(current);
                seen[current - 'a'] = true;
            } else {
                if(seen[current - 'a']) continue;
                char top = stack.peek();
                while (lastIndex[top - 'a'] > i && current < top && !stack.isEmpty()) {
                    stack.pop();
                    seen[top - 'a'] = false;
                    if(!stack.isEmpty()) top = stack.peek();
                }
                stack.push(current);
                seen[current - 'a'] = true;
            }
        }
        Stack<Character> reverse = new Stack<>();
        while (!stack.isEmpty()) {
            reverse.push(stack.pop());
        }
        StringBuilder result = new StringBuilder();
        while (!reverse.isEmpty()) {
            result.append(reverse.pop());
        }
        return result.toString();
    }

}