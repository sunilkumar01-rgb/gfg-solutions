class Solution {
    public int minRepeats(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // Minimum repetitions needed so repeated string length >= m
        int minCount = (m + n - 1) / n;

        // Build LPS array for s2 in O(m) time
        int[] lps = computeLPS(s2);

        // Check with minCount repetitions
        if (kmpSearch(s1, s2, minCount, lps)) {
            return minCount;
        }

        // Check with one extra repetition (minCount + 1) for boundary overlap
        if (kmpSearch(s1, s2, minCount + 1, lps)) {
            return minCount + 1;
        }

        return -1;
    }

    // Searches for s2 inside s1 repeated 'repeats' times using modulo indexing (O(1) extra string space)
    private boolean kmpSearch(String s1, String s2, int repeats, int[] lps) {
        int n = s1.length();
        int m = s2.length();
        long totalLen = (long) n * repeats;

        int i = 0; // pointer for virtual repeated s1
        int j = 0; // pointer for s2

        while (i < totalLen) {
            char ch = s1.charAt(i % n);

            if (ch == s2.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return true; // Full match found
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return false;
    }

    private int[] computeLPS(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return lps;
    }
}
