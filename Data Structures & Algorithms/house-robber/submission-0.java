class Solution {
    public int rob(int[] nums) {

        int []  dp = new int [nums.length];
        Arrays.fill(dp,-1); 
        return find(nums,nums.length-1,dp);
    }

    public int find(int[] nums,int n,int [] dp){

        if(n < 0) return 0;

        if(dp[n] != -1) return dp[n];

        return dp[n]= Math.max(nums[n]+find(nums,n-2,dp),find(nums,n-1,dp));
    }
}
