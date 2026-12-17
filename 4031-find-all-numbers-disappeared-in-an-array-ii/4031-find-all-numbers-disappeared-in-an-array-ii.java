class Solution {
    public List<List<Integer>> findDisappearedNumbers(int[] nums, int lower, int upper) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] present = new boolean[upper + 1];
        for(int num : nums){
            if(num >= lower && num <= upper){
                present[num] = true;
            }
        }
        int i = lower;
        while(i <= upper){
            if(present[i]){
                i++;
                continue;
            }
            int start = i;
            while(i <= upper && !present[i]){
                i++;
            }
            int end = i-1;
            result.add(Arrays.asList(start, end));
        }
        return result;
    }
}