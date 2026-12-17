/**
 * @param {string} word1
 * @param {string} word2
 * @return {boolean}
 */
var checkAlmostEquivalent = function(word1, word2) {
    const map = new Map();

    for(let i = 0; i < word1.length; i++){
        map.set(word1[i], (map.get(word1[i])||0) + 1);
        map.set(word2[i], (map.get(word2[i]) || 0) - 1);
    }

    for(let [key, value] of map){
        if(Math.abs(value) > 3){
            return false;
        }
    }
    return true;
};