class Solution {
    public int rob(int[] nums) {
        // int n = nums.length;
        // int prev1 = nums[0];
        // int prev2 = 0;
        // for(int i = 1; i<n; i++){
        //     int pick = nums[i]+prev2;
        //     int notpick = prev1;
        //     int curr = Math.max(pick,notpick);

        //     prev2 = prev1;
        //     prev1 = curr;
        // }
        // return prev1;

        //with dp - tabulation
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        for(int i = 1; i<n; i++){
            int pick = nums[i];
            if(n<=1)return nums[i];
            if(i>1){
                pick += dp[i-2];
            }
                int notpick = dp[i-1];
                dp[i] = Math.max(pick,notpick);
        }
        return dp[n-1];

    }
}