class Solution {
    private long countAtMost(int[] nums, long limit){
        int left = 0;
        int right = nums.length-1;
        long count = 0;

        while(left < right){
            int sum = nums[left] + nums[right];
            if(sum <= limit){
                count += right - left;
                left++;
            }else{
                right--;
            }
        }
        return count;
    }
    public long countFairPairs(int[] nums, int lower, int upper) {
        Arrays.sort(nums);
        return countAtMost(nums, upper) - countAtMost(nums, (long) lower - 1);
    }
}