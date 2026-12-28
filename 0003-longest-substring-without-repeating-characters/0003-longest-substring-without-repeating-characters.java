class Solution {
    public int lengthOfLongestSubstring(String s){
        int len=s.length();
        int l=0;
        int lf=0,rt=0;
        HashSet<Character> set=new HashSet<>();
        while(rt<len){
            char ch=s.charAt(rt);
            while(lf<len && set.contains(ch)){
                set.remove(s.charAt(lf));
                lf++;
            }
            set.add(s.charAt(rt));
            l=Math.max(l,rt-lf+1); 
            rt++;
        }
        return l;
    }
}


