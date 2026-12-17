class Solution {
    public int minStartValue(int[] nums) {
        int min_value = 0;
        int sum = 0;
        for(int n : nums){
            sum += n;
            min_value = Math.min(min_value, sum);
        }
        return 1 - min_value;
    }
}