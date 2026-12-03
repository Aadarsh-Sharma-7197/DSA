class Solution {
    public boolean areOccurrencesEqual(String s) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()){
            freq[ch - 'a']++;
        }
        int max = 0;
        for(int i : freq)
            max = Math.max(i,max);
        for(int i : freq){
            if(i > 0 && i != max)
                return false;
        }
        return true;
    }
}