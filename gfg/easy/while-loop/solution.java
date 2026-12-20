import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Start counting from 0
        int i = 0;

        // Loop until i reaches n (inclusive)
        while (i <= n) {
            System.out.print(i + " ");
            i++; // Increase i by 1 on each step
        }
    }
}
