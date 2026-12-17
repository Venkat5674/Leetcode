/**
 * @param {number[]} nums
 * @return {number[]}
 */
var leftRightDifference = function(nums) {
    let n = nums.length;

    let leftSum = new Array(n).fill(0);
    let rightSum = new Array(n).fill(0);

    // Calculate left sums
    let sum = 0;

    for (let i = 0; i < n; i++) {
        leftSum[i] = sum;
        sum += nums[i];
    }

    // Calculate right sums
    sum = 0;

    for (let i = n - 1; i >= 0; i--) {
        rightSum[i] = sum;
        sum += nums[i];
    }

    // Calculate difference
    let result = new Array(n);

    for (let i = 0; i < n; i++) {
        result[i] = Math.abs(leftSum[i] - rightSum[i]);
    }

    return result;
};