import java.util.Arrays;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;
        int fullMask = totalMasks - 1;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            int curProfit = dp[mask];
            if (curProfit == -1)
                continue; // Skip unreachable states

            int pos = Integer.bitCount(mask) + 1;
            int remaining = fullMask ^ mask; // Only iterate over unprocessed nodes

            while (remaining != 0) {
                int v = Integer.numberOfTrailingZeros(remaining);
                remaining &= remaining - 1; // Clear lowest set bit

                if ((mask & prereq[v]) == prereq[v]) {
                    int nextMask = mask | (1 << v);
                    int nextProfit = curProfit + pos * score[v];
                    if (nextProfit > dp[nextMask]) {
                        dp[nextMask] = nextProfit;
                    }
                }
            }
        }

        return dp[fullMask];
    }
}