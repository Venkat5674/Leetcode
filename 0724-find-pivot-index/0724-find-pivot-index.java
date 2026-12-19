class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        int left_sum = 0;

        for(int i = 0; i < nums.length; i++){
            total += nums[i];
        }

        for(int i = 0; i < nums.length; i++){
            if((2 * left_sum) + nums[i] == total){
                return i;
            }
            left_sum += nums[i];
        }
        return -1;
    }
}