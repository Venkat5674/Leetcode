class Solution {
    public int longestMountain(int[] arr) {
        int n = arr.length;
        int maxLength = 0;

        for(int peak = 1; peak < n-1; peak++){
            if(arr[peak] > arr[peak -1] && arr[peak] > arr[peak+1]){
                int peak_left = peak;
                int peak_right = peak;

                while(peak_left > 0 && arr[peak_left - 1] < arr[peak_left]){
                    peak_left--;
                }

                while(peak_right < n-1 && arr[peak_right] > arr[peak_right+1]){
                    peak_right++;
                }
                int current_length = peak_right - peak_left+1;
                maxLength = Math.max(maxLength, current_length);
            }
        }
        return maxLength;
    }
}