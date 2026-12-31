class Solution {
    int lowerBound(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int ans = arr.length;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1; // Aur chhota index left mein dhundhein
            } else {
                low = mid + 1;  // Right side mein search karein
            }
        }

        return ans;
    }
}
