import java.util.Arrays;
class Solution {
    public int[] sortedSquares(int[] nums) {
       int n = nums.length;
        int[] main = new int[n];

        int left = 0;
        int right = n-1;
        int index = n-1;

        while(left <= right){
            int LeftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if(LeftSquare > rightSquare){
                main[index] = LeftSquare;
                left++; 
            }
            else{
                main[index] = rightSquare;
                right--;
            }
            index--;
        }
        return main;
}
}