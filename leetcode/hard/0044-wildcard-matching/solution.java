class Solution {
    public boolean isMatch(String s, String p) {
        int sIdx = 0;
        int pIdx = 0;
        int starIdx = -1;
        int matchIdx = 0;

        while (sIdx < s.length()) {
            // 1. Direct character match or '?' wildcard
            if (pIdx < p.length() && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            }
            // 2. Encountered '*': record star position and match 0 characters initially
            else if (pIdx < p.length() && p.charAt(pIdx) == '*') {
                starIdx = pIdx;
                matchIdx = sIdx;
                pIdx++;
            }
            // 3. Mismatch, but a previous '*' exists: let '*' absorb one more character
            else if (starIdx != -1) {
                pIdx = starIdx + 1;
                matchIdx++;
                sIdx = matchIdx;
            }
            // 4. Mismatch with no '*' to fall back on
            else {
                return false;
            }
        }

        // Skip any trailing '*' characters in pattern
        while (pIdx < p.length() && p.charAt(pIdx) == '*') {
            pIdx++;
        }

        return pIdx == p.length();
    }
}
