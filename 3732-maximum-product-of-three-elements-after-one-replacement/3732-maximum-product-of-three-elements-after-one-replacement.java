class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(Math.abs(nums[i]) >= max1){
                max2 = max1;
                max1 = Math.abs(nums[i]);
            }
            else if(Math.abs(nums[i]) > max2 && Math.abs(nums[i]) < max1)
                max2 = Math.abs(nums[i]);
        }
        return (long)max1*max2*(long)Math.pow(10,5);
    }
}