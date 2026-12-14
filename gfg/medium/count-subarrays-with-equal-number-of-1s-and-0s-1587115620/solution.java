import java.util.HashMap;

class Solution {
    public int countSubarray(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Base case: prefixSum 0 has occurred once before the array starts
        map.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : arr) {
            // Treat 0 as -1 and 1 as +1
            prefixSum += (num == 0) ? -1 : 1;

            // If this prefixSum was seen before, add its frequency to total count
            if (map.containsKey(prefixSum)) {
                count += map.get(prefixSum);
            }

            // Record/update the frequency of the current prefixSum
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }
}
