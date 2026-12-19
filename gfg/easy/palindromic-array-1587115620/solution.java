class Solution {
    public static boolean isPalinArray(int[] arr) {
        // Check every number in the array
        for (int num : arr) {
            if (!isPalindrome(num)) {
                return false; // Found a non-palindrome, exit early
            }
        }
        return true; // All elements are palindromes
    }

    private static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;

        // Reverse the digits of num
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        return original == reversed;
    }
}
