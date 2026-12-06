import java.util.Stack;

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        
        for (int ast : asteroids) {
            boolean destroyed = false;
            
            // Jab tak collision possible hai (stack ka top right jaa raha hai, naya left aa raha hai)
            while (!stack.isEmpty() && ast < 0 && stack.peek() > 0) {
                if (stack.peek() < -ast) {
                    stack.pop(); // Top asteroid chhota hai, destroy ho gaya
                    continue;
                } else if (stack.peek() == -ast) {
                    stack.pop(); // Dono same size ke hain, dono destroy
                }
                destroyed = true; // Naya asteroid chhota tha, destroy ho gaya
                break;
            }
            
            if (!destroyed) {
                stack.push(ast);
            }
        }
        
        int[] ans = new int[stack.size()];
        for (int i = ans.length - 1; i >= 0; i--) {
            ans[i] = stack.pop();
        }
        return ans;
    }
}