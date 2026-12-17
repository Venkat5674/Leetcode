/**
 * @param {string[]} words
 * @return {number}
 */
var similarPairs = function(words) {
    const map = new Map();

    let count = 0;

    for(word of words){
        let str = [...new Set(word)].sort().join();
        map.set(str, (map.get(str) || 0) + 1);
    }

    for(let [key, value] of map){
         count += value * (value - 1) / 2;
    }
    return count;
};