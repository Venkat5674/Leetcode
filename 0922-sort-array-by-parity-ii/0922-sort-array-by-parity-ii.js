/**
 * @param {number[]} nums
 * @return {number[]}
 */
var sortArrayByParityII = function(nums) {
   let even = 0;
   let odd = 1;

   while(even < nums.length && odd <nums.length){
    while(even < nums.length && nums[even]%2 === 0){
        even = even + 2;
    }
    while(odd < nums.length && nums[odd]%2 !== 0){
        odd = odd + 2;
    }
    if(even < nums.length && odd < nums.length){
        let temp = nums[even];
        nums[even] = nums[odd];
        nums[odd] = temp;
    }
   }
   return nums;
};