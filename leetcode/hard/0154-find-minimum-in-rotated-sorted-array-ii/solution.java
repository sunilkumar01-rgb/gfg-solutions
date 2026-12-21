class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[high]) {
                // Minimum is strictly in the right half
                low = mid + 1;
            } else if (nums[mid] < nums[high]) {
                // Minimum is at mid or in the left half
                high = mid;
            } else {
                // nums[mid] == nums[high]: duplicate obscures pivot, shrink high safely
                high--;
            }
        }

        return nums[low];
    }
}
