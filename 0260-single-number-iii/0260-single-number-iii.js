/**
 * @param {number[]} nums
 * @return {number[]}
 */
var singleNumber = function(nums) {
    let xorAll = 0;

    for(let num of nums){
        xorAll ^= num;
    }

    let mask = xorAll & -xorAll;

    let group1 = 0;
    let group2 = 0;

    for(let num of nums){
        if((num & mask) === 0){
            group1 ^= num;
        }else{
            group2 ^= num;
        }
    }
    return [group1, group2];
};