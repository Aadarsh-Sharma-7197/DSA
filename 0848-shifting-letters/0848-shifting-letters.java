class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] arr = s.toCharArray();
        int n = shifts.length;
        long[] preSum = new long[n];
        preSum[n-1] = shifts[n-1];
        for(int i = n-2; i >= 0; i--){
            preSum[i] = shifts[i] + preSum[i+1]; 
        }
        for(int i = 0; i < n; i++){
            arr[i] = (char)((arr[i] - 'a' + preSum[i]) % 26 + 'a');
        }
        return new String(arr);
    }
}