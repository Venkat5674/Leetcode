/**
 * @param {string} s
 * @return {string}
 */
var longestNiceSubstring = function(s) {
    let res=""

    for(let i = 0; i < s.length; i++){
        let set = new Set();

        for(let j = i;j < s.length; j++){
            set.add(s[j]);

            let val=true

            for(let ch of set){

                let substr=ch
                
                if(substr==ch.toLowerCase()){
                    substr=ch.toUpperCase()
                }else{
                    substr=ch.toLowerCase()
                }
                if(!set.has(substr)){
                    val=false
                    break
                }
            }
            if(val && j-i+1>res.length) res=s.slice(i,j+1)
        }
    }
    return res
};