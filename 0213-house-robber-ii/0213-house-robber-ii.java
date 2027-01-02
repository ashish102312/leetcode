class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1)return nums[0];
        //rules
        int felement = solve(nums,0,n-2);//0-9
        int lelement = solve(nums,1,n-1);//1-10
        return Math.max(felement, lelement);
    }
    public int solve(int[]nums , int start,int end){
        int prev1 = 0;
        int prev2 = 0;
        for(int i = start; i<=end; i++){
            int pick = nums[i] + prev2;
            int notpick = prev1;
            int curr = Math.max(pick,notpick);

            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}