import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        int n = presum.length;
        ArrayList<Integer> result = new ArrayList<>(n);

        // First element is identical to presum[0]
        result.add(presum[0]);

        // Reconstruct remaining elements by subtracting the previous prefix sum
        for (int i = 1; i < n; i++) {
            result.add(presum[i] - presum[i - 1]);
        }

        return result;
    }
}
