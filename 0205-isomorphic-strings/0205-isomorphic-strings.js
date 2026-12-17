/**
 * @param {string} s
 * @param {string} t
 * @return {boolean}
 */
var isIsomorphic = function(s, t) {
    if(s.length !== t.length){
        return false;
    }
    const Map_S_to_T = {};
    const Map_T_to_S = {};

    for(let i = 0;  i<s.length; i++){
        const CharS = s[i];
        const CharT = t[i];
    if(Map_S_to_T[CharS] !== undefined && Map_S_to_T[CharS] !== CharT){
        return false;
    }
    if(Map_T_to_S[CharT] !== undefined && Map_T_to_S[CharT] !== CharS){
        return false;
    }
    Map_S_to_T[CharS] = CharT;
    Map_T_to_S[CharT] = CharS;
    }
    return true;
};