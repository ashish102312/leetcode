class Solution {
    public int fib(int n) {
        // int[] dp = new int[n+1];
        // Arrays.fill(dp,-1);
        // return solve(n,dp);

        //by talubation
        // int[] dp = new int[n+1];
        // if(n<=1)return n;
        // dp[0] = 0;
        // dp[1] = 1;
        // for(int i = 2; i<=n; i++){
        //     dp[i] = dp[i-1] + dp[i-2];
        // }
        // return dp[n];

        //space optimization
        if(n<=1)return n;
        int prev2 = 0;
        int prev1 = 1;
        for(int i = 2; i<=n; i++){
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
    // public int solve(int n ,int[] dp){
    //     //base case1 
    //     if(n<=1) return n ;
    //     //base case2
    //     if(dp[n] != -1)return n;
    //     //cal
    //     dp[n] = solve(n-1,dp) + solve(n-2,dp);
    //     return dp[n];
    // }
}