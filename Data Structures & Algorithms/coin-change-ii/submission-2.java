class Solution {
    public int change(int amount, int[] coins) {
        int m = coins.length;

        int[][] dp = new int[m + 1][amount + 1];
        dp[0][0] = 1;

        for(int i = 1; i <= m; i++) {
            int x = coins[i - 1];
            for(int j = 0; j <= amount; j++) {
                dp[i][j] = dp[i - 1][j]; //skip
                if(j >= x) {
                    dp[i][j] += dp[i][j - x];
                }
            }
        }
        return dp[m][amount];
    }
}
