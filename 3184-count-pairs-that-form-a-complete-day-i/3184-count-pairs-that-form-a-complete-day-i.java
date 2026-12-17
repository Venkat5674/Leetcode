class Solution {
    public int countCompleteDayPairs(int[] hours) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int count = 0;

        for(int hour : hours){
            int remainder = hour % 24;
            if(remainder == 0){
                count += map.getOrDefault(0, 0);
            }else{
                count += map.getOrDefault(24 - remainder, 0);
            }
            map.put(remainder, map.getOrDefault(remainder, 0) + 1);
        }
        return count;
    }
}