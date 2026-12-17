class Solution {
    public boolean divideArray(int[] nums) {
       if(nums.length%2 != 0){
        return false;
       }
       int max = Integer.MIN_VALUE;
       for(int num : nums){
        max = Math.max(num, max);
       }

       int[] frequncy = new int[max+1];

       for(int num : nums){
        frequncy[num]++;
       }
       for(int i = 0; i <frequncy.length; i++){
        if(frequncy[i] % 2 != 0){
            return false;
        }
       }
       return true;

    }
}