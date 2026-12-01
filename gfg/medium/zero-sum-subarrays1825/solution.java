import java.util.HashMap;

class Solution {
    public int findSubarray(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case: Sum 0 ek baar pehle hi aa chuka hai

        int count = 0;
        int sum = 0;

        for (int num : arr) {
            sum += num;

            if (map.containsKey(sum)) {
                count += map.get(sum);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}