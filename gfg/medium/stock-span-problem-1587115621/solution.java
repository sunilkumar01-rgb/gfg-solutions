import java.util.Stack;

class Solution {
    public static ArrayList<Integer> calculateSpan(int[] price) {
        int n = price.length;
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            // Jab tak stack ka top current price se chhota ya barabar hai, pop karo
            while (!stack.isEmpty() && price[stack.peek()] <= price[i]) {
                stack.pop();
            }

            // Agar stack khali hai, matlab aaj tak ka sabse bada price hai
            if (stack.isEmpty()) {
                ans.add(i + 1);
            } else {
                ans.add(i - stack.peek());
            }

            stack.push(i);
        }

        return ans;
    }
}