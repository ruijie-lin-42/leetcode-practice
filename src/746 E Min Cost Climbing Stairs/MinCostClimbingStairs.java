public class MinCostClimbingStairs {

    // 每级台阶需要花费cost[i]，可以选择走到下一阶或者两阶台阶，求爬到最高点需要的最少花费
    static void main() {
        System.out.println("cost = [10,15,20], expected 15, actual " + minCostClimbingStairs(new int[]{10, 15, 20}));
        System.out.println("cost = [1,100,1,1,1,100,1,1,100,1], expected 6, actual " + minCostClimbingStairs(new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1}));
    }

    // dp，dp[i]表示当前台阶再迈步需要花费的最少数量，也就是从上一级或者两级台阶迈过来的花费加上当前台阶继续往上爬的花费
    // 最后爬到最顶上需要看最后两个，要么从倒数第二阶迈两步要么从倒数第一阶迈一步
    // 1ms 44mb
    public static int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        dp[0] = cost[0];
        dp[1] = cost[1];
        for (int i = 2; i < dp.length; i++) {
            dp[i] = Math.min(dp[i - 1], dp[i - 2]) + cost[i];
        }
        return Math.min(dp[cost.length - 1], dp[cost.length - 2]);
    }

}
