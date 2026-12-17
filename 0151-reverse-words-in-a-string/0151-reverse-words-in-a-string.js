/**
 * @param {string} s
 * @return {string}
 */
var reverseWords = function(s) {
    let res = s.trim().split(/\s+/);
    res = res.reverse();
    result = res.join(" ");
    return result;
};