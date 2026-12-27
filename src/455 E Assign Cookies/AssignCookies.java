import java.util.Arrays;

public class AssignCookies {

    // 分饼干，每个孩子i有一个贪婪因子g[i]，我拥有的饼干i具有大小s[i]，只有饼干大小大于孩子的贪婪因子的时候才能给这个孩子分配饼干，找到最大能分配饼干的孩子数量
    static void main() {
        System.out.println("g[1,2,3], s[1,1], expected: 1, actual: " + findContentChildren(new int[]{1, 2, 3}, new int[]{1, 1}));
        System.out.println("g[1,2], s[1,2,3], expected: 2, actual: " + findContentChildren(new int[]{1, 2}, new int[]{1, 2, 3}));
    }

    // 貌似只有暴力解，就是直接排序然后两个数组从小到大分别找，不知道为什么感觉我的特别慢
    // 15ms beats 60.10% 51.58mb beats 37.19%
    static int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int result = 0, j = 0;
        for (int i = 0; i < g.length && j < s.length; i++) {
            if (s[j] >= g[i]) result++;
            else i--;
            j++;
        }
        return result;
    }

}