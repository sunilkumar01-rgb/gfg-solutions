import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumSubarrayMax(nums) - sumSubarrayMin(nums);
    }

    // Calculates the sum of minimums across all subarrays
    private long sumSubarrayMin(int[] nums) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            // Use -infinity sentinel at i == n to flush remaining stack elements
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                total += count * nums[mid];
            }
            stack.push(i);
        }
        return total;
    }

    // Calculates the sum of maximums across all subarrays
    private long sumSubarrayMax(int[] nums) {
        int n = nums.length;
        long total = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            // Use +infinity sentinel at i == n to flush remaining stack elements
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                total += count * nums[mid];
            }
            stack.push(i);
        }
        return total;
    }
}
