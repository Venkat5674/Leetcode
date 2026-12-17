class Solution {
    public int[] resultArray(int[] nums) {
       int[] arr1 = new int[nums.length];
       int[] arr2 = new int[nums.length];

       int index1 = 0;
       int index2 = 0;

       arr1[index1] = nums[0];
       index1++;
       arr2[index2] = nums[1];
       index2++;

       for(int i = 2; i < nums.length; i++){
        int lastElementarr1 = arr1[index1-1];
        int lastElementarr2 = arr2[index2-1];

        if(lastElementarr1 > lastElementarr2){
            arr1[index1] = nums[i];
            index1++;
        }else{
            arr2[index2] = nums[i];
            index2++;
        }
       }

       int[] result = new int[nums.length];
       int resultindex = 0;

       for(int i = 0; i < index1; i++){
        result[resultindex] = arr1[i];
        resultindex++;
       }

       for(int i = 0; i < index2; i++){
        result[resultindex] = arr2[i];
        resultindex++;
       }
       return result;
    }
}