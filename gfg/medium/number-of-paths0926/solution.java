class Solution {
    long numberOfPaths(int m, int n) {
        long MOD = 1000000007;
        // Total steps = (m-1) + (n-1)
        // Hum (m-1) down steps choose kar rahe hain total steps me se
        int N = m + n - 2;
        int R = Math.min(m - 1, n - 1);

        long res = 1;
        // nCr calculation
        for (int i = 1; i <= R; i++) {
            res = (res * (N - R + i)) % MOD;
            res = (res * modInverse(i, MOD)) % MOD;
        }
        return res;
    }

    private long modInverse(long a, long m) {
        return power(a, m - 2, m);
    }

    private long power(long base, long exp, long mod) {
        long res = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) res = (res * base) % mod;
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}