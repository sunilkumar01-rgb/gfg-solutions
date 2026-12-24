import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        ArrayList<Integer> smallDivisors = new ArrayList<>();
        ArrayList<Integer> largeDivisors = new ArrayList<>();

        // Loop from 1 to sqrt(n)
        for (int i = 1; (long) i * i <= n; i++) {
            if (n % i == 0) {
                smallDivisors.add(i);
                // Avoid adding sqrt(n) twice for perfect squares
                if (i != n / i) {
                    largeDivisors.add(n / i);
                }
            }
        }

        // Append larger divisors in reverse order to maintain ascending order
        for (int i = largeDivisors.size() - 1; i >= 0; i--) {
            smallDivisors.add(largeDivisors.get(i));
        }

        return smallDivisors;
    }
}
