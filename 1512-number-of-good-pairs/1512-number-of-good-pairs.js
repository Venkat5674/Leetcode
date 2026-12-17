/**
 * @param {number[]} nums
 * @return {number}
 */
var numIdenticalPairs = function(nums) {
    const map = new Map();
    let count  = 0;

    for(let num of nums){
        map.set(num, (map.get(num)|| 0) + 1);
    }

    for (const [key, value] of map) {
    const pair = Math.floor(value * (value - 1) / 2);
    count += pair;
  }

    return count;
};