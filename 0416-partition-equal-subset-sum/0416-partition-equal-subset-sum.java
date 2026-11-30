class Solution {
    public boolean rec(int []nums,int i,int sum,int target,Boolean [][]dp){
        if(sum==target){
            return true;
        }
        if(i>=nums.length || sum>target){
            return false;
        }
        if(dp[i][sum]!=null){
            return dp[i][sum];
        }

        boolean inc=rec(nums,i+1,sum+nums[i],target,dp);
        boolean exc=rec(nums,i+1,sum,target,dp);

        dp[i][sum]=inc||exc;

        return dp[i][sum];
    }

    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
        }

        if(sum%2!=0){
            return false;
        }

        int target=sum/2;

        Boolean [][]dp=new Boolean[nums.length][target+1];

        return rec(nums,0,0,target,dp);
    }
}