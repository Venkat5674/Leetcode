class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
     if(k <= 1){
        return 0;
     }

     int window_start = 0;
     int Product = 1;
     int subarray_count = 0;

     for(int window_end = 0; window_end<nums.length; window_end++){
        Product *= nums[window_end];
    
     while(Product >= k){
        Product /= nums[window_start];
        window_start++;
        
     }

     int windowSize = window_end - window_start + 1;
     subarray_count +=windowSize;  
    }
    return subarray_count;
    }
}