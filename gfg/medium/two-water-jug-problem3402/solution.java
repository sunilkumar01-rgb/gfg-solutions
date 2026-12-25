class Solution {
    public int minSteps(int m, int n, int d) {
        // Agar target d dono jugs se bada hai, toh measure karna impossible hai
        if (d > Math.max(m, n)) {
            return -1;
        }

        // Agar d, gcd(m, n) se divisible nahi hai, toh bhi impossible hai
        if (d % gcd(m, n) != 0) {
            return -1;
        }

        // Dono tarikon (m -> n aur n -> m) mein se minimum steps return karo
        return Math.min(pour(m, n, d), pour(n, m, d));
    }

    // Helper function: fromCap wale jug se toCap wale jug mein paani transfer karne ke steps
    private int pour(int fromCap, int toCap, int d) {
        int from = fromCap;
        int to = 0;
        int step = 1; // Pehla step: fromCap jug ko fill kiya

        while (from != d && to != d) {
            // Kitna paani transfer kar sakte hain
            int temp = Math.min(from, toCap - to);

            // Paani transfer karo
            to += temp;
            from -= temp;
            step++;

            // Check karo kya target mil gaya
            if (from == d || to == d) {
                break;
            }

            // Agar pehla jug khaali ho gaya, toh use dobara bharo
            if (from == 0) {
                from = fromCap;
                step++;
            }

            // Agar doosra jug full ho gaya, toh use khaali karo
            if (to == toCap) {
                to = 0;
                step++;
            }
        }

        return step;
    }

    // Euclidean algorithm se GCD nikalne ke liye
    private int gcd(int a, int b) {
        if (b == 0) {
            return a;
        }
        return gcd(b, a % b);
    }
}
