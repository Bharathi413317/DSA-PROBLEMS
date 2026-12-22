// 
class Solution {
    public int minDeletion(String s, int k) {
        ArrayList<Integer> count = new ArrayList<>();
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count.add(freq[i]);
            }
        }

        Collections.sort(count, Collections.reverseOrder());

        int ans = 0;

        for (int i = k; i < count.size(); i++) {
            ans += count.get(i);
        }

        return ans;
    }
}