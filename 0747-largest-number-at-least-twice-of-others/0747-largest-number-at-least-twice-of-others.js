/**
 * @param {number[]} nums
 * @return {number}
 */
var dominantIndex = function(nums) {
    let max = 0;
    let maxIndex = 0;

    for(let i = 0; i < nums.length; i++){
        if(max < nums[i]){
            max = nums[i];
            maxIndex = i;
        }
    }

    for(let i = 0; i < nums.length; i++){
        if(i !== maxIndex && max < nums[i]*2){
            return -1;
        }
    }
    return maxIndex;
};