/**
 * @param {number[]} nums
 * @return {number[]}
 */
var majorityElement = function(nums) {
    const map = new Map();
    const result = [];

    for(let num of nums){
        map.set(num, (map.get(num)|| 0) + 1);
    }

    let threshold = nums.length/3;

    for(let [key, value] of map){
        if(value > threshold){
            result.push(key);
        }
    }
    return result;
};