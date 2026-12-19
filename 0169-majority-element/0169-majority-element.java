class Solution {
    public int majorityElement(int[] nums) {
        int cnt = 0;
        int curr = nums[0];
        for(int i = 0; i < nums.length; i++){
            if(curr == nums[i])
                cnt++;
            else{
                if(cnt > 0)
                    cnt--;
                else{
                    cnt = 1;
                    curr = nums[i];
                }
            }
        }
        return curr;
    }
}