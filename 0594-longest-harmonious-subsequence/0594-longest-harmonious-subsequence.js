/**
 * @param {number[]} nums
 * @return {number}
 */
var findLHS = function(nums) {
    nums.sort((a,b) => a -b);
    let left = 0;
    let right = 1;
    let res = 0;

    while(right < nums.length){
        let diff = nums[right] - nums[left];
        if(diff == 1){
            res = Math.max(res, right - left + 1);
            right++;
        }else if(diff < 1){
            right++;
        }else{
            left++;
        }
    }
    return res;
};