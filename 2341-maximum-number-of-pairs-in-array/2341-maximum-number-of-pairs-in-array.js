/**
 * @param {number[]} nums
 * @return {number[]}
 */
var numberOfPairs = function(nums) {
    const map = new Map();
    const result = [];
    let pair = 0;
    let leftover = 0;
    for(let num of nums){
        map.set(num, (map.get(num) || 0) + 1);
    }

    for(let [key, value] of map){
        pair += Math.floor(value / 2);
        leftover += value % 2;
        
    }

    return [pair, leftover];
};