class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        List<Integer>lst=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int a=bulbs.get(i);
            hm.put(a,hm.getOrDefault(a,0)+1);
        }
        for(int key:hm.keySet()){
            int b=hm.get(key);
            if(b%2==1) lst.add(key);
        }
    
        Collections.sort(lst);
        return lst;
        
    }
}