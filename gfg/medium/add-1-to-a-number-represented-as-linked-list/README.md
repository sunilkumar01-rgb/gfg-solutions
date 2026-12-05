# Add 1 to a Linked List Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given head of a linked list where each node contains a single digit. The digits together represent a number formed by concatenating the node values in order. Add 1 to this number and return the head of the modified linked list.

 **Examples :** 

```
Input: Head: 4->5->6
Output: 457

Explanation: 4->5->6 represents 456 and when 1 is added it becomes 457. 

```

```
Input: Head: 1->2->3
Output: 124
 
Explanation:  1->2->3 represents 123 and when 1 is added it becomes 124. 
```

```
Input: Head: 0->0->1
Output: 002
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T10:13:19.909Z  

```java
class Solution {
    public Node addOne(Node head) {
        // Step 1: Linked List ko reverse karo
        head = reverse(head);
        Node curr = head;
        int carry = 1;

        // Step 2: Add 1 with carry logic
        while (curr != null && carry > 0) {
            int sum = curr.data + carry;
            carry = sum / 10;
            curr.data = sum % 10;

            if (curr.next == null && carry > 0) {
                curr.next = new Node(carry);
                carry = 0; // Extra node add ho gaya
            }
            curr = curr.next;
        }

        // Step 3: Wapas reverse karo
        return reverse(head);
    }

    private Node reverse(Node head) {
        Node prev = null, curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/add-1-to-a-number-represented-as-linked-list/1)