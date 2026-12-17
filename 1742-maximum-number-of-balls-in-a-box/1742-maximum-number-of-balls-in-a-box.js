/**
 * @param {number} lowLimit
 * @param {number} highLimit
 * @return {number}
 */
var countBalls = function(lowLimit, highLimit) {
    const map = new Map();
    let max = 0;
  for(let num = lowLimit; num <=highLimit; num++){
    
    let temp = num;
    let sum = 0;
    
    while(temp > 0){
        sum += temp % 10;
        temp = Math.floor(temp / 10);
    }

    map.set(sum, (map.get(sum) || 0) + 1);

    
    max = Math.max(max, map.get(sum));
  }
    
    return max;
};