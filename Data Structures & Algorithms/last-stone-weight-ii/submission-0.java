class Solution {
    public int lastStoneWeightII(int[] stones) {
        int sum = 0;
        for(int s : stones) {
            sum += s;
        }
        int target = sum / 2;
        int m = stones.length;
        
        boolean[][] dp = new boolean[m + 1][target + 1];
        dp[0][0] = true;
        for(int i = 1; i <= m; i++) {
            int x = stones[i - 1];
            for(int j = 0; j <= target; j++) {
                dp[i][j] = dp[i - 1][j]; //skip
                if(j >= x) {
                    dp[i][j] = dp[i][j] || dp[i - 1][j - x];
                }
            }
        }

        for(int s = target; s >= 0; s--) {
            if(dp[m][s] == true) return sum - s - s;
        }
        return sum;
    }
}