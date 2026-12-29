import java.util.HashMap;
import java.util.Map;

class Solution {
    public int minSubsets(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        int maxFreq = 0;

        for (int num : arr) {
            int count = freq.getOrDefault(num, 0) + 1;
            freq.put(num, count);
            maxFreq = Math.max(maxFreq, count);
        }

        return maxFreq;
    }
}
