class Solution {
    public void printHollowRect(int n, int m) {
        // Outer loop for n rows
        for (int i = 1; i <= n; i++) {
            // Inner loop for m columns
            for (int j = 1; j <= m; j++) {
                // Print '*' on any of the four outer edges
                if (i == 1 || i == n || j == 1 || j == m) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
