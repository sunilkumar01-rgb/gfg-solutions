class Solution {
    static int closestNumber(int n, int m) {
        int q = n / m;

        // 1. First candidate multiple of m (closer to zero)
        int n1 = m * q;

        // 2. Second candidate multiple of m (cast to long to avoid int overflow)
        int n2 = ((long) n * m) > 0 ? (m * (q + 1)) : (m * (q - 1));

        // 3. Return the candidate closer to n (on a tie, n2 has larger absolute value)
        if (Math.abs(n - n1) < Math.abs(n - n2)) {
            return n1;
        } else {
            return n2;
        }
    }
}
