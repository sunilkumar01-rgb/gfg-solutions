import java.util.*;

class Solution {
    public List<Integer> threeDivisors(List<Integer> query) {
        List<Integer> ans = new ArrayList<>();
        if (query.isEmpty()) return ans;

        // Find max N to precompute primes
        int maxN = 0;
        for (int num : query) {
            maxN = Math.max(maxN, num);
        }

        // Sieve of Eratosthenes for primes up to sqrt(maxN)
        int limit = (int) Math.sqrt(maxN);
        boolean[] isPrime = new boolean[limit + 1];
        Arrays.fill(isPrime, true);
        if (limit >= 0) isPrime[0] = false;
        if (limit >= 1) isPrime[1] = false;

        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Count primes for each query
        for (int num : query) {
            int count = 0;
            int maxPrime = (int) Math.sqrt(num);
            for (int i = 2; i <= maxPrime; i++) {
                if (isPrime[i]) {
                    count++;
                }
            }
            ans.add(count);
        }

        return ans;
    }
}