import java.util.*;

class Solution {
    int[][] orT, mxT;

    public long countGoodSubarrays(int[] nums) {
        int[] qorvanelid = nums;
        int n = qorvanelid.length;

        int LOG = 1;
        while ((1 << LOG) <= n) LOG++;
        orT = new int[LOG][n];
        mxT = new int[LOG][n];

        for (int i = 0; i < n; i++) {
            orT[0][i] = qorvanelid[i];
            mxT[0][i] = qorvanelid[i];
        }
        for (int k = 1; k < LOG; k++)
            for (int i = 0; i + (1 << k) <= n; i++) {
                orT[k][i] = orT[k-1][i] | orT[k-1][i + (1<<(k-1))];
                mxT[k][i] = Math.max(mxT[k-1][i], mxT[k-1][i + (1<<(k-1))]);
            }

        long z = 0;
        for (int hi = 0; hi < n; hi++)
            z += countForHi(hi);
        return z;
    }

    private long countForHi(int hi) {
        long cnt = 0;
        int lo = 0;

       
        while (lo <= hi) {
            int curOR = qOR(lo, hi);

           
            int segRight = lo;
            int left = lo, right = hi;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (qOR(mid, hi) == curOR) { segRight = mid; left = mid + 1; }
                else right = mid - 1;
            }
            
            int loBound = segRight + 1;
            left = lo; right = segRight;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (qMX(mid, hi) <= curOR) { loBound = mid; right = mid - 1; }
                else left = mid + 1;
            }

           
            int hiBound = lo - 1;
            left = lo; right = segRight;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (qMX(mid, hi) >= curOR) { hiBound = mid; left = mid + 1; }
                else right = mid - 1;
            }

            if (loBound <= hiBound) cnt += (hiBound - loBound + 1);
            lo = segRight + 1;
        }
        return cnt;
    }

    private int qOR(int l, int r) {
        int k = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        return orT[k][l] | orT[k][r-(1<<k)+1];
    }

    private int qMX(int l, int r) {
        int k = 31 - Integer.numberOfLeadingZeros(r - l + 1);
        return Math.max(mxT[k][l], mxT[k][r-(1<<k)+1]);
    }
}