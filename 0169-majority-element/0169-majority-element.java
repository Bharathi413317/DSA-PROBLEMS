class Solution {
    public int majorityElement(int[] nums) {
        int count=0;
        int el=nums[0];
        for(int i=0;i<nums.length;i++){
            if(count==0){
                el=nums[i];
                count=1;
            }else if(el==nums[i]){
                count++;

            }else{
                count--;
            }
           
        }
        int cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==el) cnt2++;
        }
        if(cnt2>nums.length/2){
            return el;
        }
        return -1;
    }
}