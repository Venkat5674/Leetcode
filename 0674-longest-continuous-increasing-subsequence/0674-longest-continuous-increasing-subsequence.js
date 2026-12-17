/**
 * @param {number[]} nums
 * @return {number}
 */
var findLengthOfLCIS = function(nums) {
    let count = 0;
    let result = 0;

    for(let right = 0; right < nums.length; right++){
        if(right  === 0 || nums[right - 1] < nums[right]){
            count++;
            result = Math.max(result, count);
        }else{
            count = 1;
        }
    }
    return result;
};