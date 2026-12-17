class Solution {
    public int numberOfSubstrings(String s) {
        int[] lastSeen = {-1, -1, -1}; 
        long count = 0;
        
        for (int j = 0; j < s.length(); j++) {
            lastSeen[s.charAt(j) - 'a'] = j;
            
            int minIndex = Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2]));
            
            count += (minIndex + 1);
        }
        
        return (int) count;
    }

}