# Get Min from Stack

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Implement a class  **SpecialStack**  that supports following operations:

- push(x) – Insert an integer x into the stack.
- pop() – Remove the top element from the stack.
- peek() – Return the top element from the stack. If the stack is empty, return -1.
- getMin() – Retrieve the minimum element from the stack in O(1) time. If the stack is empty, return -1.
- isEmpty() –  Return true if stack is empty, else false

There will be a sequence of queries  **queries**  **[][]**. The queries are represented in numeric form:

- 1 x : Call push(x)
- 2:  Call pop()
- 3: Call peek()
- 4: Call getMin()
- 5: Call isEmpty()

The driver code will process the queries, call the corresponding functions, and print the outputs of peek(), getMin(), isEmpty() operations.
You only need to implement the above five functions.

 **Examples:** 

```
Input: queries[][] = [[1, 2], [1, 3], [3], [2], [4], [1, 1], [4]]
Output: [3, 2, 1]
Explanation: 
push(2): Stack is [2]
push(3): Stack is [2, 3]
peek(): Top element is 3
pop(): Removes 3, stack is [2]
getMin(): Minimum element is 2
push(1): Stack is [2, 1]
getMin(): Minimum element is 1
```

```
Input: queries[][] = [[3], [4], [5], [1, 7], [4]]
Output: [-1, -1, true, 7]
Explanation:
peek(): Stack is empty, returns -1
getMin(): Stack is empty, returns -1
isEmpty(): true
push(7): Stack is [7]
getMin(): Minimum element is 7
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-13T06:29:09.613Z  

```java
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

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/get-minimum-element-from-stack/1)