class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] preSum = new long[n];
        long[] postSum = new long[n];
        preSum[0] = nums[0];
        postSum[n-1] = nums[n-1];
        for(int i = 1; i < n; i++){
            preSum[i] = preSum[i-1] + nums[i];
            postSum[n - i - 1] = postSum[n - i] + nums[n - i - 1];
        }
        for(int i = 0; i < n; i++){
            if(i == n - 1){
                nums[i] = (int)(preSum[i]/n);
            }
            else
                nums[i] = (int)Math.abs(preSum[i]/(i+1) - postSum[i+1]/(n-i-1));
        }
        int index = -1;
        int min = Integer.MAX_VALUE;
        for(int i = 0; i < n; i++){
            if(min > nums[i]){
                index = i;
                min = nums[i];
            }

        }
        return index;
    }
}