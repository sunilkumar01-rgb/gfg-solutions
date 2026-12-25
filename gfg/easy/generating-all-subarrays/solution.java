import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> getSubArrays(int[] arr) {
        List<List<Integer>> result = new ArrayList<>();
        int n = arr.length;

        // Outer loop: starting index 'i'
        for (int i = 0; i < n; i++) {
            List<Integer> currentSubarray = new ArrayList<>();

            // Inner loop: ending index 'j'
            for (int j = i; j < n; j++) {
                currentSubarray.add(arr[j]);

                // Current subarray ki copy result mein add karein
                result.add(new ArrayList<>(currentSubarray));
            }
        }

        return result;
    }
}
