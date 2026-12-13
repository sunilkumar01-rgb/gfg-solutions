import java.util.Stack;

class SpecialStack {
    Stack<Integer> stack;
    Stack<Integer> minStack;

    SpecialStack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    void push(int x) {
        stack.push(x);
        // Agar minStack khali hai ya naya element current min se chhota/barabar hai
        if (minStack.isEmpty() || x <= minStack.peek()) {
            minStack.push(x);
        }
    }

    void pop() {
        if (!stack.isEmpty()) {
            int popped = stack.pop();
            // Agar popped element hi minimum tha, toh minStack se bhi hatao
            if (popped == minStack.peek()) {
                minStack.pop();
            }
        }
    }

    int peek() {
        if (stack.isEmpty()) return -1;
        return stack.peek();
    }

    boolean isEmpty() {
        return stack.isEmpty();
    }

    int getMin() {
        if (minStack.isEmpty()) return -1;
        return minStack.peek();
    }
}
