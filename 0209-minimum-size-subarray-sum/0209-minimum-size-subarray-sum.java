class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minimum_length = Integer.MAX_VALUE;
        int left = 0;
        int current_sum = 0;

        for(int right = 0; right<nums.length; right++){
            current_sum += nums[right];

            while(current_sum >= target){
                if(right - left + 1 < minimum_length){
                    minimum_length = right - left + 1;
                }
                current_sum -= nums[left];
                left++;
            }
        }
        return minimum_length != Integer.MAX_VALUE ? minimum_length : 0;
    }
}