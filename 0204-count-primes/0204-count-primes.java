class Solution {
    public int countPrimes(int n) {
       if(n < 2){
        return 0;
       }
       int count = 0;

       boolean[] res = new boolean[n];
       for(int i = 2; i < n; i++){
        res[i] = true;
       }

       for(int j = 2; j*j < n; j++){
        if(res[j] == true){
            for(int k = j*j; k<n; k+=j){
                res[k] = false;
            }
        }
       }
       for(int a = 2; a<n; a++){
        if(res[a] == true){
            count++;
        }
       }
       return count;
    }
}