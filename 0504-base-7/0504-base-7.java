class Solution {
    public String convertToBase7(int num) {
        StringBuilder ans = new StringBuilder();
        if(num == 0)
            return "0";
        int neg = 0;
        if(num < 0){
            neg = 1;
            num = -num;
        }
        while(num != 0){
            ans.append(num % 7);
            num /= 7;
        }
        if(neg == 1)
            ans.append("-");
        return ans.reverse().toString();
    }
}