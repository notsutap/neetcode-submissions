class Solution {
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        int m = profit.size();
        int n = weight.size();
        int cap = capacity;

        int dp[][] = new int[m + 1][cap + 1]; //extra taken for no items
        //and zero capacity
        int maxProfit = 0;
        for(int i = 1; i <= m; i++) {
            for(int j = 0; j <= cap; j++) {
                int skip = dp[i - 1][j];
                int include = 0;
                if(j - weight.get(i - 1) >= 0) {
                    include = profit.get(i - 1) + dp[i - 1][j - weight.get(i - 1)];
                }
                dp[i][j] = Math.max(include, skip);
            }
        }
        return dp[m][cap];
    }
}
