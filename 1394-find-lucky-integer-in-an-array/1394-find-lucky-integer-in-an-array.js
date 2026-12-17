/**
 * @param {number[]} arr
 * @return {number}
 */
var findLucky = function(arr) {
    const map = new Map();
    let max = -1;
    for(let num of arr){
        map.set(num, (map.get(num) || 0)+1);
    }

    for(let [key, value] of map){
        if(value === key){
            max = Math.max(max,key);
        }
    }
    return max;
};