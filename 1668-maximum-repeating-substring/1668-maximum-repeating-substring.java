
class Solution {
    int rec(String sequence,String word,int i){
        if(i+word.length()>sequence.length()) return 0;
        if(sequence.substring(i,i+word.length()).equals(word)){
            return 1+rec(sequence,word,i+word.length());
        }
     return 0;

    }
    public int maxRepeating(String sequence, String word) {
      int max=0;
      for(int i=0;i<sequence.length();i++){
        max=Math.max(max,rec(sequence,word,i));
      }
      return max;
        
    }
}