import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> frequencyCount(int[] arr) {
        int n = arr.length;

        // 1. Create an array of size n to store frequencies (0-indexed)
        int[] freq = new int[n];

        // 2. Count each element (subtract 1 to convert 1-based value to 0-based index)
        for (int num : arr) {
            freq[num - 1]++;
        }

        // 3. Copy the counts into an ArrayList as required by the return type
        ArrayList<Integer> result = new ArrayList<>(n);
        for (int count : freq) {
            result.add(count);
        }

        return result;
    }
}
