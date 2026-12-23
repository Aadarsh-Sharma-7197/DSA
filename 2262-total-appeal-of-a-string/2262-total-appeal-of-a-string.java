class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last,-1);
        long ans = 0;
        long cur = 0;
        for(int i = 0; i < s.length(); i++){
            int idx = s.charAt(i) - 'a';
            cur += i - last[idx];
            ans += cur;
            last[idx] = i;
        }
        return ans;
    }
}