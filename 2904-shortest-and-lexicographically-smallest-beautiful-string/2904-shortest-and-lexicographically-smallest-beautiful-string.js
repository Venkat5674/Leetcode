/**
 * @param {string} s
 * @param {number} k
 * @return {string}
 */
/**
 * @param {string} s
 * @param {number} k
 * @return {string}
 */
var shortestBeautifulSubstring = function(s, k) {
    let ones = [];

    for (let i = 0; i < s.length; i++) {
        if (s[i] === '1') {
            ones.push(i);
        }
    }

    if (ones.length < k) {
        return "";
    }

    let answer = "";

    for (let i = 0; i + k - 1 < ones.length; i++) {
        let start = ones[i];
        let end = ones[i + k - 1];

        let current = s.slice(start, end + 1);

        if (answer === "" || current.length < answer.length) {
            answer = current;
        }
        else if (current.length === answer.length && current < answer) {
            answer = current;
        }
    }

    return answer;
};