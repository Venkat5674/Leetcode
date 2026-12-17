class Solution {
    public int largestInteger(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        // Sliding window
        for (int left = 0; left <= n - k; left++) {

            HashSet<Integer> set = new HashSet<>();

            // Create current window
            for (int right = left; right < left + k; right++) {
                set.add(nums[right]);
            }

            // Count how many windows contain each number
            for (int num : set) {
                map.put(num, map.getOrDefault(num, 0) + 1);
            }
        }

        // Find largest number appearing in exactly one window
        int answer = -1;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                answer = Math.max(answer, entry.getKey());
            }
        }

        return answer;
    }
}