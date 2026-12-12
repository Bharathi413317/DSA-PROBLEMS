class Solution {
    public long maxProduct(int[] nums) {
      
        int zerocount=0;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) zerocount++;
        }
        if(zerocount>1 && (nums.length<=4)) return 0;
      
        Arrays.sort(nums);
        long a=Math.abs((long)nums[0]*nums[n-1]);
        long max=    Math.max(a,Math.max(Math.abs((long)nums[0]*nums[1]),Math.abs((long)nums[n-1]*nums[n-2])));

        return max*(long)Math.pow(10,5);

        
    }
}