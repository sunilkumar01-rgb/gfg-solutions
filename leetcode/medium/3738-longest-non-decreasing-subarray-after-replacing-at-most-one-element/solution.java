import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        int[] suff = new int[n];
        Arrays.fill(pref, 1);
        Arrays.fill(suff, 1);
        int best = 1;

        for (int k = 1; k < n; k++) {
            if (nums[k - 1] <= nums[k]) {
                pref[k] = pref[k - 1] + 1;
            }
            best = Math.max(best, Math.min(n, pref[k] + 1));
        }

        for (int k = n - 2; k >= 0; k--) {
            if (nums[k] <= nums[k + 1]) {
                suff[k] = suff[k + 1] + 1;
            }
        }

        for (int k = 1; k < n - 1; k++) {
            if (nums[k - 1] <= nums[k + 1]) {
                best = Math.max(best, pref[k - 1] + 1 + suff[k + 1]);
            }
        }

        return best;
    }
}
