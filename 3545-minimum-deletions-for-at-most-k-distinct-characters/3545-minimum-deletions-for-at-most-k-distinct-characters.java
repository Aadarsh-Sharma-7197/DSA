class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray())
            freq[ch - 'a']++;
        List<int[]> list = new ArrayList<>();
        int cnt = 0;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0){
                cnt++;
                list.add(new int[]{i,freq[i]});
            }
        }
        Collections.sort(list,(a,b) -> a[1] - b[1]);
        int x = cnt - k;
        int ans = 0;
        for(int i = 0; i < x; i++){
            ans += list.get(i)[1];
        }
        return ans;
    }
}