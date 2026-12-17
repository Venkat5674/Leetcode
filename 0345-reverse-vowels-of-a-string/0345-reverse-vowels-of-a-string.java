class Solution {
    public String reverseVowels(String s) {
        char[] word = s.toCharArray();
        String vowels = "aeiouAEIOU";

        for (int start = 0, end = s.length() - 1; start < end; start++, end--) {
            
            while (start < end && vowels.indexOf(word[start]) == -1) {
                start++;
            }
            
            while (start < end && vowels.indexOf(word[end]) == -1) {
                end--;
            }
            char temp = word[start];
            word[start] = word[end];
            word[end] = temp;
        }

        return new String(word);
    }
}