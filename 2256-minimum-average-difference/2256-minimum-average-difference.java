class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
    long []ps=new long[n+1];
        ps[0]=0;
     
        for(int i=1;i<=nums.length;i++){
               ps[i]=ps[i-1]+nums[i-1];
        }long min=Long.MAX_VALUE;
        int ind=-1;
        for(int i=0;i<nums.length;i++){
           long a=ps[i+1]/(i+1);

            long b=0;
            if(i!=n-1){
                b=(ps[n]-ps[i+1])/(n-i-1);
            }
            if(Math.abs(a-b)<min){
                min=Math.abs(a-b);
                ind=i;
            }

        }return ind;

        
    }
}