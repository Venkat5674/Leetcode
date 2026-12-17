class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] counts = new int[26];
        // Step 1: Initialize Character Counts Array
        for(int i=0;i<chars.length();i++)
        {
            counts[chars.charAt(i)-'a']++;
        }
        int res =0 ;
        // Step 3: Check Words
        for(String s : words)
        {
            if(canForm(s,counts))
                // Step 4: Calculate Lengths
                res+=s.length();
        }
        return res;
    }

    boolean canForm(String word, int[] counts)
    {
        int counts1[] =counts.clone();
        for(int i =0;i<word.length();i++)
        {
            if(--counts1[word.charAt(i)-'a']<0)
                return false;
        }
        return true;
    }
}