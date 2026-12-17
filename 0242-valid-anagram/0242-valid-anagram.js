/**
 * @param {string} s
 * @param {string} t
 * @return {boolean}
 */
var isAnagram = function(s, t) {
    const map1 = new Map();
    const map2 = new Map();

    for(let ch of s){
        map1.set(ch, (map1.get(ch) || 0) + 1);
    }

    for(let ch of t){
        map2.set(ch, (map2.get(ch) || 0) + 1);
    }

    if (map1.size !== map2.size) {
        return false;
    }
    for(let [key, value] of map1){
        if(map2.get(key) !== value){
            return false;
        }

    }
    return true;

};