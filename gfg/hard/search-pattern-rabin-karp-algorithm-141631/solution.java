import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rabinKarp(String text, String pattern) {
        ArrayList<Integer> result = new ArrayList<>();
        int n = text.length();
        int m = pattern.length();

        if (m > n) {
            return result;
        }

        long base = 31L;
        long mod = 1_000_000_007L;

        // 1. Precompute h = (base^(m - 1)) % mod
        long h = 1L;
        for (int i = 0; i < m - 1; i++) {
            h = (h * base) % mod;
        }

        // 2. Compute initial hashes for pattern and the first window of text
        long patHash = 0L;
        long txtHash = 0L;
        for (int i = 0; i < m; i++) {
            patHash = (patHash * base + (pattern.charAt(i) - 'a' + 1)) % mod;
            txtHash = (txtHash * base + (text.charAt(i) - 'a' + 1)) % mod;
        }

        // 3. Slide the window over text from index 0 to n - m
        for (int i = 0; i <= n - m; i++) {
            // If hashes match, verify characters to handle potential collisions
            if (patHash == txtHash && matches(text, pattern, i)) {
                result.add(i);
            }

            // Calculate rolling hash for the next window [i + 1 ... i + m]
            if (i < n - m) {
                long leadingVal = (text.charAt(i) - 'a' + 1) * h % mod;
                long trailingVal = text.charAt(i + m) - 'a' + 1;

                txtHash = (txtHash - leadingVal + mod) % mod;
                txtHash = (txtHash * base + trailingVal) % mod;
            }
        }

        return result;
    }

    private boolean matches(String text, String pattern, int start) {
        int m = pattern.length();
        for (int j = 0; j < m; j++) {
            if (text.charAt(start + j) != pattern.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}

