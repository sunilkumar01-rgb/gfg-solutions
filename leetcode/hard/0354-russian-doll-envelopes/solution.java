import java.util.Arrays;

class Solution {
    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);

        int[] tails = new int[envelopes.length];
        int len = 0;

        for (int[] env : envelopes) {
            int h = env[1];
            int idx = Arrays.binarySearch(tails, 0, len, h);
            if (idx < 0) idx = -(idx + 1);
            tails[idx] = h;
            if (idx == len) len++;
        }
        return len;
    }
}
