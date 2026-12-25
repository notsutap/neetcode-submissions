class Solution {
    public int coinChange(int[] coins, int amount) {
        int m = coins.length;
        int INF = amount + 1;
        int take = 0;
        int skip = 0;

        int[][] dp = new int[m + 1][amount + 1];
        for(int i = 0; i <= amount; i++) {
            dp[0][i] = INF;
        }

        dp[0][0] = 0;

        for(int i = 1; i <= m; i++) {
            for(int j = 0; j <= amount; j++) {
                int x = coins[i - 1];
                skip = dp[i - 1][j]; //skip
                take = INF;
                if(j >= x) {
                    take = dp[i][j - x] + 1;
                }
                dp[i][j] = Math.min(take, skip);
            }
        }

        return dp[m][amount] >= INF ? -1 : dp[m][amount];
    }
}
