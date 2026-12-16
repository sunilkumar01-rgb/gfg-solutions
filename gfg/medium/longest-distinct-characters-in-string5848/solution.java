import java.util.Arrays;

class Solution {
    public int longestUniqueSubstr(String s) {
        int n = s.length();

        // Stores the last seen index of every ASCII character
        int[] lastIndex = new int[256];
        Arrays.fill(lastIndex, -1);

        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < n; right++) {
            char ch = s.charAt(right);

            // If character was seen inside the current window, move 'left' past it
            if (lastIndex[ch] >= left) {
                left = lastIndex[ch] + 1;
            }

            // Update the character's latest index
            lastIndex[ch] = right;

            // Calculate current window length and update maxLen
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
