class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new LinkedList<>();

        int left = 0;
        int index = 0;

        for(int right = 0; right < n; right++){
            while(!deque.isEmpty() && deque.peekFirst() < left){
                deque.pollFirst();
            }
            while(!deque.isEmpty() && nums[deque.peekLast()] < nums[right]){
                deque.pollLast();
            }
            deque.offerLast(right);

            if(right - left + 1 == k){
                result[index++]  = nums[deque.peekFirst()];
                left++;
            }
        }
        return result;
    }
}