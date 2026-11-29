import java.util.*;

class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        int n = arr.length;
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        // Right se left traverse karo
        for (int i = n - 1; i >= 0; i--) {
            // Chhote elements ko stack se hatao
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                ans.add(0, -1); // Agar koi bada nahi mila
            } else {
                ans.add(0, stack.peek()); // Next greater element
            }

            stack.push(arr[i]);
        }

        return ans;
    }
}