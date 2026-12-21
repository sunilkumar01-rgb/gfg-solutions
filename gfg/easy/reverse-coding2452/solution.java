import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Calculate the sum using the formula n * (n + 1) / 2
        int sum = n * (n + 1) / 2;

        System.out.println(sum);
    }
}
