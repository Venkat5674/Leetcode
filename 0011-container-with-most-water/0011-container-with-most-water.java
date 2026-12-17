class Solution {
    public int maxArea(int[] height) {
        int i = 0;
        int j = height.length-1;
        int Max_water = 0;
        while(i < j){
            int water = Math.min(height[i], height[j]) * (j - i);
            Max_water = Math.max(water, Max_water);

            if(height[i] < height[j]){
                i++;
            }else{
                j--;
            }

        }
        return Max_water;
    }
}