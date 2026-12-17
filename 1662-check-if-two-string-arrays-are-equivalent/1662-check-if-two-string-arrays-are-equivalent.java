class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int left = 0; 
        int right = 0;
        int ptr1 = 0;
        int ptr2 = 0;

        while(left < word1.length && right < word2.length){
                char ch1 = word1[left].charAt(ptr1); 
                char ch2 = word2[right].charAt(ptr2);
                    if(ch1 != ch2){
                        return false;
                    }
                ptr1++;
                ptr2++;
                    if(ptr1 == word1[left].length()){
                            ptr1 = 0;
                            left++;
                        }
                    if(ptr2 == word2[right].length()){
                            ptr2 = 0;
                            right++;
                        }
        }
            return left == word1.length && right == word2.length;

    }
}