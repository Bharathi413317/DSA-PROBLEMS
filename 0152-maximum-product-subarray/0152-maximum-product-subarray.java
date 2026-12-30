// class Solution {
//     public int maxProduct(int[] nums) {
//         int res=nums[0];
//         int maxp=nums[0];
//         int minp=nums[0];
//         if(nums.length==1) return nums[0];
//         for(int i=1;i<nums.length;i++){
//             int curr=nums[i];
//             if(curr<0){
//                 int temp=maxp;
//                 maxp=minp;
//                 minp=temp;
//             }
//             maxp=Math.max(curr,maxp*curr);
//             minp=Math.min(curr,minp*curr);
//             int k=Math.max(maxp,minp);
//             res=Math.max(res,k);
//         }
//         return res;
      
//     }
// }
class Solution {
     public int maxProduct(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
 
        int n = nums.length;
        int prefixProduct = 1;
        int suffixProduct = 1;
        int bestProduct = nums[0];
 
        for (int i = 0; i < n; i++) {
            
            if (prefixProduct == 0) {
                prefixProduct = 1;
            }
            if (suffixProduct == 0) {
                suffixProduct = 1;
            }
 
            
            prefixProduct *= nums[i];
            suffixProduct *= nums[n - 1 - i];
            bestProduct = Math.max(bestProduct, Math.max(prefixProduct, suffixProduct));
        }
 
        return bestProduct;
        
     }

}