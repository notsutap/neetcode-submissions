class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for(int n : nums) {
            total += n;
        }
        if(Math.abs(target) > total || (target + total) % 2 != 0) return 0;

        int p = (target + total) / 2;
        int m = nums.length;
        int[][] dp = new int[m + 1][p + 1];
        dp[0][0] = 1;

        for(int i = 1; i <= m; i++) {
            int n = nums[i - 1];
            for(int j = 0; j <= p; j++) {
                dp[i][j] = dp[i - 1][j]; //skip
                if(j >= n) {
                    dp[i][j] += dp[i - 1][j - n];
                }
            }
        }
        return dp[m][p];
    }
}
