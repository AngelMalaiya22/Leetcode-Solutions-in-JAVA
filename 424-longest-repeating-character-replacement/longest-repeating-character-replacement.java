class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxFreq = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            int rIdx = s.charAt(right) - 'A';
            freq[rIdx]++;

            // Track the highest frequency of any single character in the window
            if (freq[rIdx] > maxFreq) {
                maxFreq = freq[rIdx];
            }

            // If characters to replace > k, shrink the window from the left
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            // Update the maximum valid window length
            int windowLen = right - left + 1;
            if (windowLen > maxLen) {
                maxLen = windowLen;
            }
        }

        return maxLen;
    }
}