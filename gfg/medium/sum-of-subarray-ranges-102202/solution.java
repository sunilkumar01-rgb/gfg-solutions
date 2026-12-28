import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int subarrayRanges(int[] arr) {
        long maxSum = sumSubarrayExtremes(arr, true);
        long minSum = sumSubarrayExtremes(arr, false);
        return (int) (maxSum - minSum);
    }

    private long sumSubarrayExtremes(int[] arr, boolean isMax) {
        int n = arr.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long sum = 0;

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || (isMax ? arr[stack.peek()] <= arr[i] : arr[stack.peek()] >= arr[i]))) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long) (mid - left) * (right - mid);
                sum += arr[mid] * count;
            }
            stack.push(i);
        }
        return sum;
    }
}
