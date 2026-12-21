import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Loop from 1 to 10 to print the multiplication table
        for (int i = 1; i <= 10; i++) {
            System.out.print((n * i) + " ");
        }
    }
}
