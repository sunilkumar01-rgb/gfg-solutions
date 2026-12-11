class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        
        // Edge case: if s is longer than t, it can never be a subsequence
        if (m > n) {
            return false;
        }

        // pref[i] = max characters from start of 's' matched in t[0...i-1]
        int[] pref = new int[n + 1];
        int sIdx = 0;
        for (int i = 0; i < n; i++) {
            if (sIdx < m && s.charAt(sIdx) == t.charAt(i)) {
                sIdx++;
            }
            pref[i + 1] = sIdx;
        }

        // Case 1: Already a valid subsequence with 0 replacements
        if (pref[n] == m) {
            return true;
        }

        // suff[i] = max characters from end of 's' matched in t[i...n-1]
        int[] suff = new int[n + 1];
        sIdx = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (sIdx >= 0 && s.charAt(sIdx) == t.charAt(i)) {
                sIdx--;
            }
            suff[i] = (m - 1) - sIdx;
        }

        // Case 2: Try using t[i] to match the 1 replaced character in 's'
        for (int i = 0; i < n; i++) {
            if (pref[i] + 1 + suff[i + 1] >= m) {
                return true;
            }
        }

        return false;
    }
}
