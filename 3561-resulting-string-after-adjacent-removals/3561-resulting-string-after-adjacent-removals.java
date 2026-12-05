class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        st.push(s.charAt(0));
        for(int i = 1; i < s.length(); i++){
            int val = 0;
            if(!st.isEmpty()){
                val = Math.abs((st.peek() - 'a') - (s.charAt(i) - 'a'));
            }
            if(val == 1 || val == 25)
                st.pop();
            else
                st.push(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}