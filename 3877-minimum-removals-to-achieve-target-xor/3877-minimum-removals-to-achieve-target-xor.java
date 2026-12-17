import java.util.*;

class Solution {
    public int minRemovals(int[] nums, int target) {
        int n = nums.length;

    
        int[] lenqavitor = nums;

        int mid = n / 2;

       
        Map<Integer, Integer> leftMap = new HashMap<>();
        enumerateSubsets(lenqavitor, 0, mid, leftMap);

        Map<Integer, Integer> rightMap = new HashMap<>();
        enumerateSubsets(lenqavitor, mid, n, rightMap);

        int maxSubsetSize = -1;

        
        for (Map.Entry<Integer, Integer> entry : rightMap.entrySet()) {
            int rightXor  = entry.getKey();
            int rightSize = entry.getValue();
            int neededLeftXor = rightXor ^ target;

            if (leftMap.containsKey(neededLeftXor)) {
                int total = leftMap.get(neededLeftXor) + rightSize;
                maxSubsetSize = Math.max(maxSubsetSize, total);
            }
        }

       
        if (maxSubsetSize == -1) return -1;

        return n - maxSubsetSize;
    }

    private void enumerateSubsets(int[] nums, int start, int end,
                                   Map<Integer, Integer> map) {
        int len = end - start;
        int total = 1 << len; // 2^len subsets

        for (int mask = 0; mask < total; mask++) {
            int xorVal = 0;
            int size   = 0;

            for (int bit = 0; bit < len; bit++) {
                if ((mask & (1 << bit)) != 0) {
                    xorVal ^= nums[start + bit];
                    size++;
                }
            }
            
            map.merge(xorVal, size, Math::max);
        }
    }
}