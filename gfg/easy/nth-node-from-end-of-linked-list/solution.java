class Solution {
    public int getKthFromLast(Node head, int k) {
        Node fast = head;
        Node slow = head;

        // Fast pointer ko k steps aage badhao
        for (int i = 0; i < k; i++) {
            if (fast == null) return -1; // Agar list ki length k se chhoti hai
            fast = fast.next;
        }

        // Ab dono pointers ko ek saath badhao
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        return slow.data;
    }
}