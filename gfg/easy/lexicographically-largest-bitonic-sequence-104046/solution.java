class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long available = (long) r - l + 1;

        // Maximum possible length 2 * (r - l) + 1 ho sakti hai
        if (n > 2 * available - 1) {
            return new int[]{-1};
        }

        int[] ans = new int[n];

        // Decreasing part (including peak 'r') ko jitna lamba ho sake utna rakhein
        // Taaki peak jitna ho sake left mein aaye aur array lexicographically largest bane
        int decLen = (int) Math.min(n - 1, available);
        int incLen = n - decLen; // Peak se pehle wale increasing elements ki ginti

        int idx = 0;

        // 1. Strictly increasing part fill karein: (r - incLen) se (r - 1) tak
        int startInc = r - incLen;
        for (int i = 0; i < incLen; i++) {
            ans[idx++] = startInc + i;
        }

        // 2. Peak 'r' aur strictly decreasing part fill karein
        for (int i = 0; i < decLen; i++) {
            ans[idx++] = r - i;
        }

        return ans;
    }
}
