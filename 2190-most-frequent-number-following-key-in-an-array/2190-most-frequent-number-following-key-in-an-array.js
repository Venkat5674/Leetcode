var mostFrequent = function(nums, key) {
    let freq = new Map();
    let maxCount = 0;
    let result = 0;

    for (let i = 0; i < nums.length - 1; i++) {
        if (nums[i] === key) {
            let target = nums[i + 1];
            freq.set(target, (freq.get(target) || 0) + 1);

            if (freq.get(target) > maxCount) {
                maxCount = freq.get(target);
                result = target;
            }
        }
    }

    return result;
};