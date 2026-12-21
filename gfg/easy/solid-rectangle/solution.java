class Solution {
    public void printSolidRectangle(int n, int m) {
        // Outer loop for each row (1 to n)
        for (int i = 0; i < n; i++) {
            // Inner loop for each column (1 to m)
            for (int j = 0; j < m; j++) {
                System.out.print("* ");
            }
            // Move to the next line after printing one full row
            System.out.println();
        }
    }
}
