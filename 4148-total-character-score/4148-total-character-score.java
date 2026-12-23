class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);

        }
        int pt=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            if(hm.containsKey(ch)){
                if(hm.get(ch)<limits[i]){
                    pt+=hm.get(ch);
                }else{
                    pt+=limits[i];
                }
            }
        }return pt;
    }
}