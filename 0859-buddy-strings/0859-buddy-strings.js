/**
 * @param {string} s
 * @param {string} goal
 * @return {boolean}
 */
var buddyStrings = function(s, goal) {
    if(s.length !== goal.length){
        return false;
    }

    const differences = [];

    for(let i = 0; i < s.length; i++){
        if(s[i] !== goal[i]){
            differences.push(i);
        }
    }

    if (differences.length === 1 || differences.length > 2) {
        return false;
    }

    if(differences.length === 2){
        const i = differences[0];
        const j = differences[1];

        return (s[i] === goal[j] && s[j] ===goal[i]);
    }

    const map = new Map();

    for(const ch of s){
        map.set(ch, (map.get(ch)|| 0) + 1);
        if(map.get(ch) >= 2){
            return true;
        }
    }
    return false;
};