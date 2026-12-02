class Solution {
    public int longestSubstr(String s, int k) {
        int[] count = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            // Current character ki frequency badhao
            count[s.charAt(right) - 'A']++;

            // Window me sabse zyada baar aane wale character ki frequency track karo
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);

            // Agar window size - maxFreq > k, matlab k se zyada characters replace karne padenge
            // Toh window ko left se shrink karo
            if ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}