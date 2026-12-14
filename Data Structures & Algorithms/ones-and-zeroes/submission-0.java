class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int len = strs.length;
        int[][][] dp = new int[len + 1][m + 1][n + 1];

        for(int i = 1; i <= len; i++) {
            int zeroes = 0;
            int ones = 0;
            for(char c : strs[i - 1].toCharArray()) {
                if(c == '0') {
                    zeroes++;
                } else {
                    ones++;
                }
            }

            for(int z = 0; z <= m; z++) {
                for(int o = 0; o <= n; o++) {
                    dp[i][z][o] = dp[i - 1][z][o]; //skip
                    if(z >= zeroes && o >= ones) {
                        dp[i][z][o] = Math.max(dp[i - 1][z][o], dp[i - 1][z - zeroes][o - ones] + 1);
                    }
                }
            }
        }
        return dp[len][m][n];
    }
}