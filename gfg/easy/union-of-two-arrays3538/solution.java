import java.util.ArrayList;
import java.util.HashSet;

class Solution {
    public static ArrayList<Integer> findUnion(int[] a, int[] b) {
        // HashSet automatically stores only unique elements
        HashSet<Integer> set = new HashSet<>();

        // Add all elements from the first array
        for (int num : a) {
            set.add(num);
        }

        // Add all elements from the second array
        for (int num : b) {
            set.add(num);
        }

        // Convert the HashSet into an ArrayList and return
        return new ArrayList<>(set);
    }
}
