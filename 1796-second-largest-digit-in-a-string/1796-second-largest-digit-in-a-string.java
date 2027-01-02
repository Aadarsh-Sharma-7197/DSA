class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int ans = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch) && ch - '0' > max){
                ans = max;
                max = ch - '0'; 
            }
            if(Character.isDigit(ch) && ch - '0' > ans && ch - '0' != max)
                ans = ch - '0';
        }
        return ans;
    }
}