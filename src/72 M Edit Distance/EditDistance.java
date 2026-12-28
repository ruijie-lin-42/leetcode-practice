public class EditDistance {

    // 给两个词语，通过在第一个词语中添加或删除或替换某个字母，求第一个词语变成第二个词语最少的操作步数
    static void main() {
        System.out.println("word1 = \"horse\", word2 = \"ros\", expected 3, actual " + minDistance("horse", "ros"));
        System.out.println("word1 = \"intention\", word2 = \"execution\", expected 5, actual " + minDistance("intention", "execution"));
        System.out.println("word1 = \"sea\", word2 = \"eat\", expected 2, actual " + minDistance("sea", "eat"));
        System.out.println("word1 = \"\", word2 = \"a\", expected 1, actual " + minDistance("", "a"));
    }

    // 二维dp，dp[i][j]表示word1到第j个字母位置变成word2到第i个字母位置所需的最少步数
    // dp[0][0]是空字符串，所以要加一
    // 比较dp[i][j]上面左边和左上角最小的，分别对应删除，添加和替换
    // 6ms beats 73.05% 47.12mb beats 8.38%
    public static int minDistance(String word1, String word2) {
        int[][] dp = new int[word2.length() + 1][word1.length() + 1];
        dp[0][0] = 0;
        for (int i = 1; i < dp[0].length; i++) dp[0][i] = i;
        for (int i = 1; i < dp.length; i++) dp[i][0] = i;
        for (int row = 1; row < dp.length; row++) {
            for (int col = 1; col < dp[0].length; col++) {
                if (word1.charAt(col - 1) == word2.charAt(row - 1)) {
                    dp[row][col] = dp[row - 1][col - 1];
                } else {
                    dp[row][col] = Math.min(Math.min(dp[row - 1][col], dp[row][col - 1]), dp[row - 1][col - 1]) + 1;
                }
            }
        }
        return dp[dp.length - 1][dp[0].length - 1];
    }

}
