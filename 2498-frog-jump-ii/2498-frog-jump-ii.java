class Solution {
    public int maxJump(int[] stones) {
        int n = stones.length;
        int ans = Math.abs(stones[1]-stones[0]);
        for(int i = 2; i<n; i++){
            int jump = stones[i] - stones[i-2];
            ans= Math.max(ans,jump);
        }
        return ans;
    }
}