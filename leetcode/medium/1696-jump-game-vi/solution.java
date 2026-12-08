import java.util.Deque;
import java.util.LinkedList;

class Solution {
    public int maxResult(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n];
        dp[0] = nums[0];
        
        Deque<Integer> deque = new LinkedList<>();
        deque.offer(0); // Indexes store karega, values decreasing order me
        
        for (int i = 1; i < n; i++) {
            // Window se bahar wale index hatao
            while (deque.peekFirst() < i - k) {
                deque.pollFirst();
            }
            
            // Max score update karo
            dp[i] = nums[i] + dp[deque.peekFirst()];
            
            // Naye index ko deque me daalo (Monotonic maintain karo)
            while (!deque.isEmpty() && dp[deque.peekLast()] <= dp[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
        }
        return dp[n - 1];
    }
}