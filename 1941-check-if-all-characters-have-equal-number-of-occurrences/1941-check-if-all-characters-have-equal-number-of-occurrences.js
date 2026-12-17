/**
 * @param {string} s
 * @return {boolean}
 */
var areOccurrencesEqual = function(s) {
    const map =  new Map();

    for(let ch of s){
        map.set(ch, (map.get(ch) || 0) + 1);
    }

    return new Set(map.values()).size === 1;
};