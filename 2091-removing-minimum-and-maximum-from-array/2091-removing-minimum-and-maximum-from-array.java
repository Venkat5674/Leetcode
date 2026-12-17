class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;

        int minIndex = 0;
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            if (nums[i] < nums[minIndex]) {
                minIndex = i;
            }

            if (nums[i] > nums[maxIndex]) {
                maxIndex = i;
            }
        }

        if (minIndex > maxIndex) {
            int temp = minIndex;
            minIndex = maxIndex;
            maxIndex = temp;
        }

        int removeFromLeft = maxIndex + 1;

        int removeFromRight = n - minIndex;

       
        int removeFromBothSides =
            (minIndex + 1) + (n - maxIndex);

        return Math.min(
            removeFromLeft,
            Math.min(removeFromRight, removeFromBothSides)
        );
    }
}