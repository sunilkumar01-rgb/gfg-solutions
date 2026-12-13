class Solution {
    public String replaceDigits(String s) {
        // Convert string to a char array so we can modify characters
        char[] arr = s.toCharArray();

        // Loop only through odd indices (1, 3, 5, ...)
        for (int i = 1; i < arr.length; i += 2) {
            // Convert digit char to int (e.g., '2' - '0' = 2)
            int shiftAmount = arr[i] - '0';
            
            // Shift the previous letter forward and store it
            arr[i] = (char) (arr[i - 1] + shiftAmount);
        }

        // Convert the modified array back to a String
        return new String(arr);
    }
}
