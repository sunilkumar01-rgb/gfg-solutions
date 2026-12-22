class Solution {
    public void printTillN(int n) {
        // Base case: stop when n reaches 0
        if (n == 0) {
            return;
        }

        // First recursively print 1 to n - 1
        printTillN(n - 1);

        // Then print n followed by a space
        System.out.print(n + " ");
    }
}
