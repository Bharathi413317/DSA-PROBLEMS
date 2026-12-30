class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0];
        int maxp=nums[0];
        int minp=nums[0];
        if(nums.length==1) return nums[0];
        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            if(curr<0){
                int temp=maxp;
                maxp=minp;
                minp=temp;
            }
            maxp=Math.max(curr,maxp*curr);
            minp=Math.min(curr,minp*curr);
            int k=Math.max(maxp,minp);
            res=Math.max(res,k);
        }
        return res;
      
    }
}