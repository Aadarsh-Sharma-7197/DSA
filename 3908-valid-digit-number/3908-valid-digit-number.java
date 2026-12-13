class Solution {
    public boolean validDigit(int n, int x) {
        boolean flag = false;
        while(n != 0){
            if(n % 10 == x)
                flag = true;
            if(n < 10 && n == x)
                flag = false;
            n /= 10;
        }
        return flag;
    }
}