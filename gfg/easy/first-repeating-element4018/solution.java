import java.util.HashMap;

class Solution {
    public int firstRepeated(int[] arr) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Har element ki frequency count karo
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Step 2: Left se right traverse karo aur pehla repeating element dhundho
        for (int i = 0; i < arr.length; i++) {
            if (map.get(arr[i]) > 1) {
                return i + 1; // 1-based indexing
            }
        }

        return -1;
    }
}