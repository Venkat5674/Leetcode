/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number}
 */
var findKthLargest = function(nums, k) {

    const minHeap = [];

    const push = (value) => {
        minHeap.push(value);

        let index = minHeap.length - 1;

        while (index > 0) {
            let parent = Math.floor((index - 1) / 2);

            if (minHeap[parent] <= minHeap[index]) {
                break;
            }

            [minHeap[parent], minHeap[index]] =
                [minHeap[index], minHeap[parent]];

            index = parent;
        }
    };

    const pop = () => {
        const smallest = minHeap[0];

        const last = minHeap.pop();

        if (minHeap.length > 0) {
            minHeap[0] = last;

            let index = 0;

            while (true) {
                let left = 2 * index + 1;
                let right = 2 * index + 2;
                let smallestIndex = index;

                if (
                    left < minHeap.length &&
                    minHeap[left] < minHeap[smallestIndex]
                ) {
                    smallestIndex = left;
                }

                if (
                    right < minHeap.length &&
                    minHeap[right] < minHeap[smallestIndex]
                ) {
                    smallestIndex = right;
                }

                if (smallestIndex === index) {
                    break;
                }

                [minHeap[index], minHeap[smallestIndex]] =
                    [minHeap[smallestIndex], minHeap[index]];

                index = smallestIndex;
            }
        }

        return smallest;
    };

    for (let num of nums) {
        push(num);

        if (minHeap.length > k) {
            pop();
        }
    }

    return minHeap[0];
};