/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number[]}
 */
var getAverages = function(nums, k) {

    let result = [];

    for (let i = 0; i < nums.length; i++) {
        result.push(-1);
    }

    if (k === 0) {
        return nums;
    }

    let windowSize = 2 * k + 1;

    if (windowSize > nums.length) {
        return result;
    }

    let sum = 0;


    for (let i = 0; i < windowSize; i++) {
        sum += nums[i];
    }


    result[k] = Math.floor(sum / windowSize);

    let left = 0;
    let right = windowSize;
    let center = k;

    while (right < nums.length) {

        sum -= nums[left];


        sum += nums[right];

        left++;
        right++;
        center++;

        result[center] = Math.floor(sum / windowSize);
    }

    return result;
};