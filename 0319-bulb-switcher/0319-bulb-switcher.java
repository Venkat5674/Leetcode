class Solution {
    public int bulbSwitch(int n) {
        long low = 0;
        long high = 46341;
        while(low < high){
            long mid = (low+high+1)/2;
            if(mid * mid <= n){
                low = mid;
            }else{
                high = mid -1;
            }
        }
        return (int) low;
    }
}