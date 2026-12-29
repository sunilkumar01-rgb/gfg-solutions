class Solution {
    public String multiplyStrings(String s1, String s2) {
        boolean isNeg = false;
        int start1 = 0, start2 = 0;

        if (s1.charAt(0) == '-') {
            isNeg = !isNeg;
            start1++;
        } else if (s1.charAt(0) == '+') {
            start1++;
        }

        if (s2.charAt(0) == '-') {
            isNeg = !isNeg;
            start2++;
        } else if (s2.charAt(0) == '+') {
            start2++;
        }

        int n = s1.length() - start1;
        int m = s2.length() - start2;
        int[] res = new int[n + m];

        for (int i = n - 1; i >= 0; i--) {
            int d1 = s1.charAt(start1 + i) - '0';
            for (int j = m - 1; j >= 0; j--) {
                int d2 = s2.charAt(start2 + j) - '0';
                int sum = d1 * d2 + res[i + j + 1];
                res[i + j + 1] = sum % 10;
                res[i + j] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : res) {
            if (!(sb.length() == 0 && digit == 0)) {
                sb.append(digit);
            }
        }

        if (sb.length() == 0) {
            return "0";
        }

        return isNeg ? "-" + sb.toString() : sb.toString();
    }
}
