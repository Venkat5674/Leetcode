/**
 * @param {string[]} words
 * @param {string} order
 * @return {boolean}
 */
var isAlienSorted = function(words, order) {
    const map = new Map();

    for(let i = 0; i < order.length; i++){
        map.set(order[i], i);
    }

    for(let i = 1; i <words.length; i++){
        const word1 = words[i-1];
        const word2 = words[i];

        for(let j = 0; j < word1.length; j++){
            if(j === word2.length){
                return false;
            }
            const char1 = word1[j];
            const char2 = word2[j];

            const position1 = map.get(char1);
            const position2 = map.get(char2);

            if(position1 < position2){
                break;
            }
            if(position1 > position2){
                return false;
            }
        }
    }
    return true;
};