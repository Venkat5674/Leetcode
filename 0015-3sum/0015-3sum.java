class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
        
        // Step 1: Sort the array
        Arrays.sort(nums);
        
        for (int i = 0; i < nums.length - 2; i++) {
            // Early exit: if the smallest remaining number is > 0, three positive numbers can't sum to 0
            if (nums[i] > 0) break;
            
            // Skip duplicate values for the fixed element i
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            
            int left = i + 1;
            int right = nums.length - 1;
            
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    
                    // Skip duplicates for left pointer
                    while (left < right && nums[left] == nums[left + 1]) 
                    {
                        left++;
                    }
                    // Skip duplicates for right pointer
                    while (left < right && nums[right] == nums[right - 1]) 
                    {
                    right--;
                    }
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;  // Need a larger sum -> move left rightward
                } else {
                    right--; // Need a smaller sum -> move right leftward
                }
            }
        }
        
        return result;
    }
}