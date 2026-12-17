/**
 * @param {string} s
 * @param {string} t
 * @return {character}
 */
var findTheDifference = function(s, t) {

let res = "";

if(s===""){
  return t;
}

const map = new Map();

for(let ch of s){
  map.set(ch, (map.get(ch)||0) + 1);
}

for(let ch of t){
  map.set(ch, (map.get(ch)||0) - 1);
}


for(let [key, value] of map){
  if(value < 0){
    res = key;
  }
}
return res;
};