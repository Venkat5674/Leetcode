class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        Map<Integer, Integer> x = new HashMap<>();
        for (int i = 0; i < target.length; i++) {
            x.merge(target[i], 1, Integer::sum);
        }
        for (int i = 0; i < arr.length; i++) {
            if (x.getOrDefault(arr[i], 0) == 0) return false;
            x.merge(arr[i], -1, Integer::sum);
        }
        return true;
    }
}