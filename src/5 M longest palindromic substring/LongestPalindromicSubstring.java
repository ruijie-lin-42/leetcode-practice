public class LongestPalindromicSubstring {

    public static void main(String[] args){
        System.out.println(longestPalindromic("abbcccba"));
    }
    public static String longestPalindromic(String s){
        if(s.length() == 1){
            return s;
        }
        String[][] dp = new String[s.length()][s.length()];
        for(int row = s.length() - 1;row >= 0;row--){
            for(int col = row;col <= s.length() - 1;col++){
                if(s.charAt(row) == s.charAt(col)){
                    if(col <= row + 1){
                        dp[row][col] = s.substring(row,col+1);
                    }else{
                        if(s.substring(row,col+1).length() == dp[row+1][col-1].length() + 2){
                            dp[row][col] = s.substring(row,col+1);
                        }else{
                            dp[row][col] = dp[row + 1][col].length() > dp[row][col - 1].length() ? dp[row+1][col]:dp[row][col-1];
                        }
                    }
                }else{
                    dp[row][col] = dp[row + 1][col].length() > dp[row][col - 1].length() ? dp[row+1][col]:dp[row][col-1];
                }
            }
        }
        System.out.print("  | ");
        for (int i = 0; i < s.length(); i++) {
            System.out.print(Character.toUpperCase(s.charAt(i)) + " | ");
        }
        System.out.println();
        for (int i = 0; i < dp.length; i++) {
            System.out.print(Character.toUpperCase(s.charAt(i)) + " | ");
            for (int j = 0; j < dp[0].length; j++) {
                System.out.print((dp[i][j] == null ? " " : dp[i][j] ) + " | ");
//                System.out.print((s.charAt(i) == s.charAt(j) ? "T" : "F") + " | ");
//                System.out.print((i == j ? "T" : "F") + " | ");
            }
            System.out.println();
        }
        return dp[0][s.length() - 1];
    }
}
