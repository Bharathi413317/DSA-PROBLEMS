class Solution {
    public int countPrefixes(String[] words, String s) {
        HashMap<String,Integer>hm=new HashMap<>();
        ArrayList<String>arr=new ArrayList<>();
        for(int i=0;i<words.length;i++){
            hm.put(words[i],hm.getOrDefault(words[i],0)+1);
        }StringBuilder sb=new StringBuilder();
          for(int i=0;i<s.length();i++){
              sb.append(s.charAt(i));
              arr.add(sb.toString());
          }int count=0;
          for(String str:arr){
            if(hm.containsKey(str)){
                count+=hm.get(str);
            }
          }return count;
        
    }
}