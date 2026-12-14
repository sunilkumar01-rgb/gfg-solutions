import java.util.Arrays;

class Solution {
    public String findLargest(int[] arr) {
        int n = arr.length;
        String[] strArr = new String[n];

        // 1. Convert all integers to Strings
        for (int i = 0; i < n; i++) {
            strArr[i] = String.valueOf(arr[i]);
        }

        // 2. Sort using a custom comparator: compare (b + a) vs (a + b)
        Arrays.sort(strArr, (a, b) -> (b + a).compareTo(a + b));

        // 3. Edge case: if the largest number is "0", the whole array is zeros
        if (strArr[0].equals("0")) {
            return "0";
        }

        // 4. Concatenate all sorted strings efficiently
        StringBuilder result = new StringBuilder();
        for (String s : strArr) {
            result.append(s);
        }

        return result.toString();
    }
}
