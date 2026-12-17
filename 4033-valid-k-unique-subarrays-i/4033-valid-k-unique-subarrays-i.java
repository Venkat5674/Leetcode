import java.util.*;

class Solution {

    static class Query {
        int l;
        int r;
        int index;

        Query(int l, int r, int index) {
            this.l = l;
            this.r = r;
            this.index = index;
        }
    }

    public boolean[] validSubarrays(int[] nums, int k, int[][] queries) {

        int n = nums.length;
        int q = queries.length;

        Query[] qs = new Query[q];

        for (int i = 0; i < q; i++) {
            qs[i] = new Query(
                queries[i][0],
                queries[i][1],
                i
            );
        }

        // Size of each Mo's block
        int blockSize = (int) Math.sqrt(n);

        // Sort queries according to Mo's ordering
        Arrays.sort(qs, (a, b) -> {

            int blockA = a.l / blockSize;
            int blockB = b.l / blockSize;

            if (blockA != blockB) {
                return blockA - blockB;
            }

            return a.r - b.r;
        });

        boolean[] ans = new boolean[q];

        int[] freq = new int[100001];

        int left = 0;
        int right = -1;

        int distinct = 0;
        int oddCount = 0;

        for (Query query : qs) {

            int l = query.l;
            int r = query.r;

            // Move right
            while (right < r) {
                right++;
                int value = nums[right];

                if (freq[value] == 0) {
                    distinct++;
                }

                // Change odd/even status
                if (freq[value] % 2 == 0) {
                    oddCount++;
                } else {
                    oddCount--;
                }

                freq[value]++;
            }

            // Move right backwards
            while (right > r) {
                int value = nums[right];

                freq[value]--;

                if (freq[value] == 0) {
                    distinct--;
                }

                if (freq[value] % 2 == 0) {
                    oddCount--;
                } else {
                    oddCount++;
                }

                right--;
            }

            // Move left backwards
            while (left > l) {
                left--;
                int value = nums[left];

                if (freq[value] == 0) {
                    distinct++;
                }

                if (freq[value] % 2 == 0) {
                    oddCount++;
                } else {
                    oddCount--;
                }

                freq[value]++;
            }

            // Move left forward
            while (left < l) {
                int value = nums[left];

                freq[value]--;

                if (freq[value] == 0) {
                    distinct--;
                }

                if (freq[value] % 2 == 0) {
                    oddCount--;
                } else {
                    oddCount++;
                }

                left++;
            }

            // Check validity
            ans[query.index] =
                    (distinct == k && oddCount == 0);
        }

        return ans;
    }
}