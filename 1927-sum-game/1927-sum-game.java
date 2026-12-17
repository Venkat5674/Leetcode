class Solution {
    public boolean sumGame(String num) {
        int n = num.length();
        int half = n/2;

        String left = num.substring(0, half);
        String right = num.substring(half);

        int leftSum = 0;
        int rightSum = 0;
        int leftQ = 0;
        int rightQ = 0;

        for(int i = 0; i < left.length(); i++){
            char ch = left.charAt(i);
            if(ch == '?'){
                leftQ++;
            }else{
                leftSum += ch -'0';
            }
        }

        for(int j = 0; j < right.length(); j++){
            char ch = right.charAt(j);
            if(ch == '?'){
                rightQ++;
            }else{
                rightSum += ch - '0';
            }
        }

        if(leftQ == rightQ){
            return leftSum != rightSum;
        }

       

        return 2 * (leftSum - rightSum) + 9 * (leftQ - rightQ) != 0;
    }
}