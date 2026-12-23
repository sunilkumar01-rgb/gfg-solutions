class Solution {
    double power(double b, int e) {
        long exp = e;
        if (exp < 0) {
            b = 1.0 / b;
            exp = -exp;
        }

        double result = 1.0;
        while (exp > 0) {
            // If current bit of exponent is 1, multiply result by current base
            if ((exp & 1) == 1) {
                result *= b;
            }
            b *= b;     // Square the base
            exp >>= 1;  // Divide exponent by 2
        }

        return result;
    }
}
