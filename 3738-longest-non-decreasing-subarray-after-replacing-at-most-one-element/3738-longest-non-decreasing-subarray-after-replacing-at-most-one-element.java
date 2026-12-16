class Solution {
    public int longestSubarray(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int start = 0;
        int end = nums.length-1;
        prefix[0] = 0;
        suffix[end] = end;
        for(int i = 1; i < nums.length; i++){
            if(nums[i-1] > nums[i])
                start = i;
            prefix[i] = start;
        }
        for(int i = end - 1; i >= 0; i--){
            if(nums[i] > nums[i+1])
                end = i;
            suffix[i] = end;
        }
        int ans = 1;
        for(int i = 0; i < nums.length; i++){
            int left = (i == 0) ? 0 : i - prefix[i-1];
            int right = (i == nums.length - 1) ? 0 : suffix[i+1] - i;
            ans = Math.max(ans,left+1);
            ans = Math.max(ans,right+1);
            if(i > 0 && i < nums.length - 1 && nums[i-1] <= nums[i+1])
                ans = Math.max(ans,left+right+1);
        }
        return ans;
    }
}