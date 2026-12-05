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