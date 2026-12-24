class Solution {
    public int towerOfHanoi(int n, int from, int to, int aux) {
        // Base case: 0 disks require 0 moves
        if (n == 0) {
            return 0;
        }

        // 1. Move n - 1 disks from 'from' to 'aux'
        int moves1 = towerOfHanoi(n - 1, from, aux, to);

        // 2. Move the n-th (largest) disk from 'from' to 'to' (1 move)
        int moveLargest = 1;

        // 3. Move n - 1 disks from 'aux' to 'to'
        int moves2 = towerOfHanoi(n - 1, aux, to, from);

        return moves1 + moveLargest + moves2;
    }
}
