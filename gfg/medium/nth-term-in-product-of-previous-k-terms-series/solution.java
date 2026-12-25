import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int findNthTerm(int n, int[] arr) {
        long MOD = 1000000007L;
        int k = arr.length;

        if (n < k) {
            return (int) (arr[n] % MOD);
        }

        // Two-stack technique to maintain sliding window product without division
        // Each entry stores: {value, cumulative_product_in_this_stack}
        Deque<long[]> inStack = new ArrayDeque<>();
        Deque<long[]> outStack = new ArrayDeque<>();

        // Push initial k elements into inStack
        for (int i = 0; i < k; i++) {
            long val = arr[i] % MOD;
            long prod = inStack.isEmpty() ? val : (inStack.peek()[1] * val) % MOD;
            inStack.push(new long[]{val, prod});
        }

        long ans = 0;

        for (int i = k; i <= n; i++) {
            // 1. Calculate product of current window of k elements
            long inProd = inStack.isEmpty() ? 1L : inStack.peek()[1];
            long outProd = outStack.isEmpty() ? 1L : outStack.peek()[1];
            long curr = (inProd * outProd) % MOD;

            if (i == n) {
                ans = curr;
                break;
            }

            // 2. Remove the oldest element from the window
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    long val = inStack.pop()[0];
                    long prod = outStack.isEmpty() ? val : (outStack.peek()[1] * val) % MOD;
                    outStack.push(new long[]{val, prod});
                }
            }
            outStack.pop();

            // 3. Add the newly computed term into the window
            long newInProd = inStack.isEmpty() ? curr : (inStack.peek()[1] * curr) % MOD;
            inStack.push(new long[]{curr, newInProd});
        }

        return (int) ans;
    }
}
