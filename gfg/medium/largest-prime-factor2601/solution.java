class Solution {
    static long largestPrimeFactor(int N) {
        long maxPrime = -1;
        long n = N;

        // Step 1: 2 se divide karo jab tak possible ho
        while (n % 2 == 0) {
            maxPrime = 2;
            n /= 2;
        }

        // Step 2: Ab n odd number hai, toh 3 se shuru karke sqrt(n) tak check karo
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            while (n % i == 0) {
                maxPrime = i;
                n /= i;
            }
        }

        // Step 3: Agar n abhi bhi 2 se bada hai, matlab wo khud ek prime number hai
        if (n > 2) {
            maxPrime = n;
        }

        return maxPrime;
    }
}