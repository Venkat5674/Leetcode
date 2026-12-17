class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashMap<Character, Boolean> map = new HashMap<>();
        int count = 0;

        for(int i = 0; i < jewels.length(); i++){
            map.put(jewels.charAt(i), true);
        }

        for(int j = 0; j < stones.length(); j++){
            Character ch = stones.charAt(j);

            if(map.containsKey(ch)){
                count++;
            }
        }
        return count;
    }
}