class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> blub = new TreeSet<>();
        for(int x : bulbs){
            if(!blub.remove(x)){
                blub.add(x);
            }
        }
        return new ArrayList<>(blub);
    }
}