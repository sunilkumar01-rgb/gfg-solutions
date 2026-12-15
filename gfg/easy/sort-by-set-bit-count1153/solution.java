import java.util.ArrayList;
import java.util.Collections;

class Solution {
    ArrayList<Integer> sortBySetBitCount(int[] arr) {
        // 1. Transfer elements from int[] to ArrayList<Integer>
        ArrayList<Integer> list = new ArrayList<>(arr.length);
        for (int num : arr) {
            list.add(num);
        }

        // 2. Sort descending by set bit count (Collections.sort is stable)
        Collections.sort(list, (a, b) -> Integer.compare(Integer.bitCount(b), Integer.bitCount(a)));

        return list;
    }
}
