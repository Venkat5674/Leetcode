/**
 * @param {string} s
 * @return {number}
 */
var longestPalindrome = function(s) {
    const map = new Map();

    for(let ch of s ){
        map.set(ch, (map.get(ch)||0)+1);
    }

    let length = 0;
    let hasOdd = false;

    for(let [key, value] of map){
        length += Math.floor(value/2)*2;

        if(value % 2 === 1){
            hasOdd = true;
        }
    }
    if(hasOdd){
        length++;
    }
    return length;
};