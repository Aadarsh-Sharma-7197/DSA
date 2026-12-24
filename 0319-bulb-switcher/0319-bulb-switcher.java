class Solution {
    public int bulbSwitch(int n) {
        int cnt = 0;
        for(int i = 1; n >= i * i; i++){
            cnt++;
        }
        return cnt;
    }
}