class Solution {
    public void printFloydTriangle(int n) {
        int num = 1;

        // Outer loop for n rows
        for (int i = 1; i <= n; i++) {
            // Inner loop prints 'i' numbers on the i-th row
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }
}
