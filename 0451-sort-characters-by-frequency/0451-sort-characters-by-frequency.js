/**
 * @param {string} s
 * @return {string}
 */
var frequencySort = function(s) {
    const map = new Map();

    for(let ch of s){
        map.set(ch, (map.get(ch)|| 0) + 1);
    }

    const res = [...map];

    res.sort((a, b) => b[1] - a[1]);

    const result = res.map(([char, freq]) => char.repeat(freq)).join("");

    return result;
};