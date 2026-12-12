class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        int m = nums.length;
        for(int n : nums) {
            sum += n;
        }
        if(sum % 2 != 0) return false;
        int target = sum / 2;

        boolean[][] dp = new boolean[m + 1][target + 1];

        dp[0][0] = true;

        for(int i = 1; i <= m; i++) {
            for(int j = 0; j <= target; j++) {
                boolean skip = dp[i - 1][j];
                boolean include = false;
                if(j >= nums[i - 1]) {
                    include = dp[i - 1][j - nums[i - 1]];
                }
                dp[i][j] = include || skip; 
            }
        }
        return dp[m][target];
    }
}
