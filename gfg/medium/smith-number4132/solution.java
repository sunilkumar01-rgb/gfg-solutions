class Solution {
    public boolean smithNum(int n) {
        if (isPrime(n)) return false; // Prime numbers Smith nahi hote

        int sumDigits = getDigitSum(n);
        int sumPrimeFactors = 0;

        // Prime factorization
        int temp = n;
        for (int i = 2; i * i <= temp; i++) {
            while (temp % i == 0) {
                sumPrimeFactors += getDigitSum(i);
                temp /= i;
            }
        }
        if (temp > 1) {
            sumPrimeFactors += getDigitSum(temp);
        }

        return sumDigits == sumPrimeFactors;
    }

    private int getDigitSum(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}