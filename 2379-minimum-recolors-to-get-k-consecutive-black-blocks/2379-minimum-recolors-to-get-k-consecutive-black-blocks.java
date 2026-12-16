class Solution {
    public int minimumRecolors(String blocks, int k) {
        int left = 0;
        int whites = 0;
        int recolor = Integer.MAX_VALUE;

        for(int right = 0; right < blocks.length(); right++){
            if(blocks.charAt(right) == 'W'){
                whites++;
            }
            if(right-left+1 > k){
                if(blocks.charAt(left) == 'W'){
                    whites--;
                }
                left++;
            }
            if(right-left+1 == k){
                recolor = Math.min(recolor, whites);
            }
        }

    return recolor;
    }
}