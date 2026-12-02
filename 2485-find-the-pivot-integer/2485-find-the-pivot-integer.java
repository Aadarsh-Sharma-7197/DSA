class Solution {
    public int pivotInteger(int n) {
        int sum = 0;
        int x = (n*(n+1)) >> 1;
        for(int i = 1; i <= n; i++){
            sum += i;
            if(sum == x - sum + i)
                return i;
        }
        return -1;
    }
}