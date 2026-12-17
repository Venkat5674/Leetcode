/**
 * @param {string} s1
 * @param {string} s2
 * @return {string[]}
 */
var uncommonFromSentences = function(s1, s2) {
    let arr1 = s1.split(" ");
    let arr2 = s2.split(" ");
    let result = [];

    const map = new Map;

    for(let ch of arr1){
        map.set(ch, (map.get(ch) || 0) + 1);
    }

    
    for(let ch of arr2){
        map.set(ch, (map.get(ch) || 0) + 1);
    }

    for(let [key, value] of map){
        if(value === 1){
            result.push(key);
        }
    }
    return result;
};