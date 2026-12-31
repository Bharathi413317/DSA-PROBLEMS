class Solution {
    public int maxStarSum(int[] vals, int[][] edges, int k) {
        ArrayList<List<Integer>> lst = new ArrayList<>();

        for(int i = 0; i < vals.length; i++){
            lst.add(new ArrayList<>());
        }

        for(int i = 0; i < edges.length; i++){
            int a = edges[i][0];
            int b = edges[i][1];

            lst.get(a).add(vals[b]);
            lst.get(b).add(vals[a]);
        }

        for(int i = 0; i < vals.length; i++){
            Collections.sort(lst.get(i), Collections.reverseOrder());
        }

        int max = Integer.MIN_VALUE;

        for(int i = 0; i < vals.length; i++){
            int sum = vals[i];

            for(int j = 0; j < Math.min(k, lst.get(i).size()); j++){
                if(lst.get(i).get(j) > 0){
                    sum += lst.get(i).get(j);
                }
                else{
                    break;
                }
            }

            max = Math.max(max, sum);
        }

        return max;
    }
}