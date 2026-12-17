/**
 * @param {Array} arr
 * @param {number} depth
 * @return {Array}
 */
var flat = function (arr, n) {
    const ans=[];
    //using .isArray
    (function f(array, curr) {
        for (let i=0; i<array.length; i++)
        {
            if(Array.isArray(array[i])&&curr>0)
                f(array[i], curr-1)
            else ans.push(array[i])    
        }
    })(arr, n);

    return ans
};