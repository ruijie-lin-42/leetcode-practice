import java.util.Arrays;

public class NumberOfLongestIncreasingSubsequence {

    // 给一个数组，求最长子序列的数量（不是子数组，这个不要求连续）
    static void main() {
        System.out.println("nums = [1,3,5,4,7], expected 2, actual " + findNumberOfLIS(new int[]{1, 3, 5, 4, 7}));
        System.out.println("nums = [2,2,2,2,2], expected 5, actual " + findNumberOfLIS(new int[]{2, 2, 2, 2, 2}));
        System.out.println("nums = [1,3,2], expected 2, actual " + findNumberOfLIS(new int[]{1, 3, 2}));
        System.out.println("nums = [1,2,4,3,5,4,7,2], expected 3, actual " + findNumberOfLIS(new int[]{1, 2, 4, 3, 5, 4, 7, 2}));
    }

    // 两个数组，dp数组保存至今为止最长的subsequence长度，count数组保存至今为止符合这个长度的subsequence的数量
    // 每次遍历到一个元素循环检查前面所有数值比当前位置的数字小的对应的dp和count，所以O(n^2)时间
    // 遍历完了之后数dp数组里最大值的数量（用count数）
    // 18ms beats 93.36% 45.20mb beats 25.67%
    public static int findNumberOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        int[] count = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
            count[i] = 1;
        }
        for (int i = 1; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (dp[j] + 1 > dp[i]) {
                        dp[i] = dp[j] + 1;
                        count[i] = count[j];
                    } else if (dp[j] + 1 == dp[i]) {
                        count[i] += count[j];
                    }
                }
            }
        }
        int longest = 0, numLongest = 0;
        for (int i = 0; i < count.length; i++) {
            if (longest < dp[i]) {
                longest = dp[i];
                numLongest = count[i];
            } else if (longest == dp[i]) {
                numLongest += count[i];
            }
        }
        return numLongest;
    }

}
