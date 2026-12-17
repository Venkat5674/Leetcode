public class Solution {
    public int maxActiveSectionsAfterTrade(String s) {
        int originalOnes = 0;
        int maxCombineZeros = 0;
        
        // Use -1 to represent that NO previous '0' block exists yet
        int prevZeroLen = -1; 
        
        int i = 0;
        int n = s.length();
        
        while (i < n) {
            int j = i;
            
            // Advance 'j' through identical adjacent characters
            while (j < n && s.charAt(j) == s.charAt(i)) {
                j++;
            }
            
            int currentBlockLen = j - i;
            
            if (s.charAt(i) == '1') {
                originalOnes += currentBlockLen;
            } else {
                // ONLY calculate combined zeros if we have seen a previous '0' block
                if (prevZeroLen != -1) {
                    maxCombineZeros = Math.max(maxCombineZeros, prevZeroLen + currentBlockLen);
                }
                
                // Update prevZeroLen to current block's length
                prevZeroLen = currentBlockLen;
            }
            
            i = j;
        }
        
        return originalOnes + maxCombineZeros;
    }
}