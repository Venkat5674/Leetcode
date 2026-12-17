class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        if(s.length() < p.length()){
            return ans;
        }

        int[] target = new int[26];
        int[] window = new int[26];

        for(char ch : p.toCharArray()){
            target[ch - 'a']++;
        }

        int windowStart = 0;

        for(int windowEnd = 0; windowEnd < s.length(); windowEnd++){
            window[s.charAt(windowEnd)-'a']++;

            if(windowEnd - windowStart + 1 > p.length()){
                window[s.charAt(windowStart) - 'a']--;
                windowStart++;
            }

            if(windowEnd-windowStart + 1 == p.length()){
                if(Arrays.equals(window, target)){
                    ans.add(windowStart);
                }
            }
        }
        return ans;
    }
}