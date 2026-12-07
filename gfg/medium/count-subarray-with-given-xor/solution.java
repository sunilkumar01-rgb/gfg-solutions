import java.util.HashMap;

class Solution {
    public int subarrayXor(int[] arr, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case

        int count = 0;
        int prefixXor = 0;

        for (int num : arr) {
            prefixXor ^= num;

            // Agar (prefixXor ^ k) pehle mila hai, toh un dono ke beech ka XOR k hoga
            if (map.containsKey(prefixXor ^ k)) {
                count += map.get(prefixXor ^ k);
            }

            map.put(prefixXor, map.getOrDefault(prefixXor, 0) + 1);
        }

        return count;
    }
}