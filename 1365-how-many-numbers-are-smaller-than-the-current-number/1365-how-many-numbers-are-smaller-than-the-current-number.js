/**
 * @param {number[]} nums
 * @return {number[]}
 */
var smallerNumbersThanCurrent = function(nums) {
    const map = new Map();
    let result = [];
    for(let num of nums){
        map.set(num, (map.get(num)|| 0)+1);
    }

    const countMap = new Map();

    for(let [key, value] of map){
        let count = 0;
        for(let [otherkey, othervalue] of map){
            if(key > otherkey){
                count +=othervalue;
            }
        }
       countMap.set(key, count);
    }

    for (let num of nums) {
    result.push(countMap.get(num));
    }
    return result;
};