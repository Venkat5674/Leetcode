/**
 * @param {number[]} arr
 * @param {number} k
 * @return {number}
 */
var findLeastNumOfUniqueInts = function(arr, k) {
    const map = new Map();

    for(let num of arr){
        map.set(num, (map.get(num) || 0) + 1);
    }

    const freq = Array.from(map.values());
    freq.sort((a, b) => a - b);

    let count = 0;

    for(let i = 0; i < freq.length; i++){
        if(k >= freq[i]){
            k -= freq[i];
            freq[i] = 0;
        }else{
            freq[i] -= k;
            k = 0;
        }
        if(freq[i] > 0){
            count++;
        }
    }
    return count;
};