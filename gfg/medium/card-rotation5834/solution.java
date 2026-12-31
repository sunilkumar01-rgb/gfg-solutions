import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            add(bit, n, i, 1);
        }

        int[] ans = new int[n];
        int currentRank = 0; // 0-based rank among currently available empty slots

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            int targetRank = (currentRank + k) % rem + 1; // 1-based rank to pick
            int pos = findKth(bit, n, targetRank);

            ans[pos - 1] = k;
            add(bit, n, pos, -1); // Slot occupied mark karein
            currentRank = targetRank - 1;
        }

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int x : ans) {
            res.add(x);
        }
        return res;
    }

    private void add(int[] bit, int n, int idx, int val) {
        while (idx <= n) {
            bit[idx] += val;
            idx += idx & -idx;
        }
    }

    // Binary lifting se O(log n) mein k-th empty slot dhundhein
    private int findKth(int[] bit, int n, int k) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        while (bitMask > 0) {
            int next = idx + bitMask;
            if (next <= n && bit[next] < k) {
                k -= bit[next];
                idx = next;
            }
            bitMask >>= 1;
        }
        return idx + 1;
    }
}
