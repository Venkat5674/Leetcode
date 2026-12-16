import java.util.Arrays;

class Solution {

    public int[] countServers(int n, int[][] logs, int x, int[] queries) {

        Arrays.sort(logs, (a, b) -> Integer.compare(a[1], b[1]));

        int q = queries.length;
        Integer[] idx = new Integer[q];

        for (int i = 0; i < q; i++) {
            idx[i] = i;
        }

        Arrays.sort(idx, (a, b) ->
            Integer.compare(queries[a], queries[b])
        );


        int[] cnt = new int[n + 1];
        int[] res = new int[q];

        int distinct = 0;
        int left = 0;
        int right = 0;

        for (int id : idx) {

            int t = queries[id];

            while (right < logs.length && logs[right][1] <= t) {

                int serverId = logs[right][0];

                if (cnt[serverId] == 0) {
                    distinct++;
                }

                cnt[serverId]++;
                right++;
            }

            while (left < right && logs[left][1] < t - x) {

                int serverId = logs[left][0];

                cnt[serverId]--;

                if (cnt[serverId] == 0) {
                    distinct--;
                }

                left++;
            }

            res[id] = n - distinct;
        }

        return res;
    }
}