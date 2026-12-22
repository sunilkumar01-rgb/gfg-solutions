import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // 1. Count occurrences of each lowercase character
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // 2. Sort frequencies ascending so the k largest stay at the end
        Arrays.sort(freq);

        // 3. Delete all occurrences of the (26 - k) least frequent characters
        int deletions = 0;
        for (int i = 0; i + k < 26; i++) {
            deletions += freq[i];
        }

        return deletions;
    }
}
