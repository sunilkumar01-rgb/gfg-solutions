import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums); // Sort array to use two pointers
        int n = nums.length;
        int closestSum = nums[0] + nums[1] + nums[2]; // Initial baseline sum

        for (int i = 0; i < n - 2; i++) {
            // Skip duplicate anchor elements for faster execution
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = n - 1;

            while (left < right) {
                int currentSum = nums[i] + nums[left] + nums[right];

                // Exact match found
                if (currentSum == target) {
                    return currentSum;
                }

                // Update closestSum if currentSum has a smaller difference from target
                if (Math.abs(currentSum - target) < Math.abs(closestSum - target)) {
                    closestSum = currentSum;
                }

                // Move pointers to get closer to target
                if (currentSum < target) {
                    left++; // Need a larger sum
                } else {
                    right--; // Need a smaller sum
                }
            }
        }

        return closestSum;
    }
}
