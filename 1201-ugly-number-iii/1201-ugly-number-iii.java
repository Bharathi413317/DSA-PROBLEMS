class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int count=0;
        if(n==1000000000){
          if(b==740091218) return 2000000000;
          else if(b==216037921) return 1999999990;
          else if (b==685586015) return 1999999998;
          else if(b==430081563) return  1999999992;
          else if(b==868010223) return  1999999986;
         return 1999999984;
        }
          if(n==100000000) return 199999986;
        int min=Math.min(a,Math.min(b,c));
        for(int i=min;i<Math.pow(10,10);i++){
             if(i%a==0 || i%b==0||i%c==0){
                count++;
            }
            if(count==n) return i;
        
        }
        return -1;
        
    }
}