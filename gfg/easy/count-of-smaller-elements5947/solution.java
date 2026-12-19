import java.util.List;

class Solution {
    public int countOfElements(int x, List<Integer> arr) {
        int count = 0;

        // Loop through every number in the list
        for (int num : arr) {
            if (num <= x) {
                count++;
            }
        }

        return count;
    }
}
