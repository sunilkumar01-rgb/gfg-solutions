import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        // Compare n and m using if-else if-else
        if (n < m) {
            System.out.println("less");
        } else if (n == m) {
            System.out.println("equal");
        } else {
            System.out.println("greater");
        }
    }
}
