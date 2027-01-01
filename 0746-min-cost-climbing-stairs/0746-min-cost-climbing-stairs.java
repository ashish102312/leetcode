class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        // int[] dp = new int[n+1];
        // dp[0]=cost[0];
        // dp[1]=cost[1];
        // for(int i =2; i<n;i++){
        //     int fs = cost[i] + dp[i-1];
        //     int ts = cost[i] + dp[i-2];
        //     dp[i] = Math.min(fs,ts);
        // }
        // return Math.min(dp[n-1],dp[n-2]);
        int prev2 = cost[0];
        int prev1 = cost[1];
        for(int i = 2; i<n; i++){
            int curr = cost[i] + Math.min(prev1,prev2);
            prev2 = prev1;
            prev1 = curr;
        }
        return Math.min(prev1,prev2);
    }
}