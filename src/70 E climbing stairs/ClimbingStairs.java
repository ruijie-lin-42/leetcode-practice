public class ClimbingStairs {
    public static void main(String[] args){
        System.out.println(climbStairs(2));
    }
    public static int climbStairs(int n){
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        int idx = 2;
        while(idx <= n){
            dp[idx] = dp[idx-2] + dp[idx-1];
            idx++;
        }
        return dp[n];
    }
}