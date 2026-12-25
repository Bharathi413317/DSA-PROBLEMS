class Solution {
    public int maxSubArray(int[] nums) {
         int maxsum=nums[0];
         int currsum=nums[0];
         for(int r=1;r<nums.length;r++){
            currsum=Math.max(nums[r]+currsum,nums[r]);
            maxsum=Math.max(maxsum,currsum);

         }
         return maxsum;
       
       
      
       }
}