import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        Deque<Integer> dq = new ArrayDeque<>();

        for (int num : arr) {
            // Insert at front if deque is empty or current element >= current front
            if (dq.isEmpty() || num >= dq.peekFirst()) {
                dq.addFirst(num);
            } else {
                // Otherwise, append to the back so we don't weaken the front
                dq.addLast(num);
            }
        }

        return new ArrayList<>(dq);
    }
}
