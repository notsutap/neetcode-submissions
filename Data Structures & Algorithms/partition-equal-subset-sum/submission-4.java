class Solution {
    public boolean canPartition(int[] nums) {
        int s = 0, target = 0, m = nums.length;
        for(int n : nums) {
            s += n;
        }
        if(s % 2 != 0) return false;

        target = s / 2;
        boolean[][] dp = new boolean[m + 1][target + 1];
        dp[0][0] = true;

        for(int i = 1; i <= m; i++) {
            int ele = nums[i - 1];
            for(int j = 0; j <= target; j++) {
                dp[i][j] = dp[i - 1][j];
                if(j >= ele) {
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - ele];
                }
            }
        }
        return dp[m][target];
    }
}
