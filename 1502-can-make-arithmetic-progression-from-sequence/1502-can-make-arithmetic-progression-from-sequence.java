class Solution {
    public boolean canMakeArithmeticProgression(int[] arr) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        int n = arr.length;
        for(int i = 0 ; i < n ; i++){
            if(arr[i]>max){
                max = arr[i];
            }
            if(arr[i]<min){
                min = arr[i];
            }
        }
        if((max-min)%(n-1)!=0)return false;
        int d = (max-min)/(n-1);
        if (d==0)return true;
        
        boolean[] exists = new boolean[n];
        for(int i = 0 ; i < n ; i++){
            if((arr[i]-min)%d!=0)return false;
            int m = (arr[i]-min)/d;
            if(exists[m])return false;
            exists[m] = true;
        }
        return true;
    }
}