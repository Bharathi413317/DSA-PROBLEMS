class Solution {
    public int secondHighest(String s) {
        int min=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
        int a=ch-'0';
            if(a>min){
                min=a;
            }
            }
        }int min2=-1;
         for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int a=ch-'0';
         if(Character.isDigit(ch)){
            if(a>min2 && a<min){
                min2=a;
            }
         }
        }return min2;
        
    }
}