class Solution {
    public long calculateScore(String[] instructions, int[] values) {
        int n=values.length;
        long []vis=new long[n];
        long ans=0;
        int i=0;
        while((i>=0 && i<n) && vis[i]!=1){
            String s=instructions[i];
            if(s.equals("add")){
                ans+=values[i];
                vis[i]=1;
                i++;
            }else{
                vis[i]=1;
               i=i+values[i];
            }
        }
        return ans;
        
    }
}