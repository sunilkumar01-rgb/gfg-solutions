class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // First two elements are always valid
        int k = 2;

        for (int i = 2; i < n; i++) {
            // Allow at most two copies of the same value
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}
