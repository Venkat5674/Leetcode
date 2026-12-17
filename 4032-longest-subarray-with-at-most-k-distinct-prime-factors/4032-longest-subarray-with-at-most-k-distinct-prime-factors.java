class Solution {
    public int longestSubarray(int[] nums, int k) {

        int n = nums.length;
        int maxValue = 100000;

        
        int[] spf = new int[maxValue + 1];

        for (int i = 2; i <= maxValue; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= maxValue; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }

       
        int[][] factors = new int[n][];

        for (int i = 0; i < n; i++) {
            int x = nums[i];

            int count = 0;
            int temp = x;

            while (temp > 1) {
                int prime = spf[temp];
                count++;

                while (temp % prime == 0) {
                    temp /= prime;
                }
            }

            int[] current = new int[count];

            temp = x;
            int index = 0;

            while (temp > 1) {
                int prime = spf[temp];
                current[index++] = prime;

                while (temp % prime == 0) {
                    temp /= prime;
                }
            }

            factors[i] = current;
        }

        int[] morvanelith = nums;

        int[] primeFrequency = new int[maxValue + 1];

        int left = 0;
        int distinct = 0;
        int answer = 0;

        for (int right = 0; right < n; right++) {

          
            for (int prime : factors[right]) {
                if (primeFrequency[prime] == 0) {
                    distinct++;
                }

                primeFrequency[prime]++;
            }

            
            while (distinct > k) {

                for (int prime : factors[left]) {
                    primeFrequency[prime]--;

                    if (primeFrequency[prime] == 0) {
                        distinct--;
                    }
                }

                left++;
            }

         
            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }
}