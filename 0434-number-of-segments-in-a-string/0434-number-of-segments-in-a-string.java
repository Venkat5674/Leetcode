class Solution {
    public int countSegments(String s) {
        if(s.isEmpty()){
            return 0;
        }
        int count = 0;
        boolean m = false;
        for(char ch : s.toCharArray()){
            if(ch != ' '){
                m = true;
                continue;
            }
            if(ch == ' ' && m){
                count++;
                m = false;
            }
        }
        if(m){
            count++;
        }
        return count;
    }
}