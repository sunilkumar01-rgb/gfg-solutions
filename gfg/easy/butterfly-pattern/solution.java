class Solution {
    public void printButterflyPattern(int n) {
        // 1. Upper half (rows 1 to n - 1)
        for (int i = 1; i < n; i++) {
            printRow(n, i);
        }

        // 2. Middle row (all 2n - 1 stars)
        for (int j = 1; j <= 2 * n - 1; j++) {
            System.out.print("*");
        }
        System.out.println();

        // 3. Lower half (rows n - 1 down to 1)
        for (int i = n - 1; i >= 1; i--) {
            printRow(n, i);
        }
    }

    private void printRow(int n, int i) {
        // Left wing stars
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        // Middle spaces: 2 * (n - i) - 1
        for (int j = 1; j <= 2 * (n - i) - 1; j++) {
            System.out.print(" ");
        }
        // Right wing stars
        for (int j = 1; j <= i; j++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
