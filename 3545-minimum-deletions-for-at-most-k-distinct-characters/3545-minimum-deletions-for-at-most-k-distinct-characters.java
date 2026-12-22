class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer>hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            hm.put(s.charAt(i),hm.getOrDefault(s.charAt(i),0)+1);
        }
       if(hm.size()<=k){
        return 0;
       }ArrayList<Integer>lst=new ArrayList<>(hm.values());
       Collections.sort(lst,Collections.reverseOrder());
       int ans=0;
       for(int i=k;i<lst.size();i++){
        ans+=lst.get(i);
       }return ans;
        
    }
}