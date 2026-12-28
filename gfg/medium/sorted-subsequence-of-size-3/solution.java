import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> find3Numbers(int[] arr) {
        ArrayList<Integer> ans = new ArrayList<>();
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        int prevFirst = Integer.MAX_VALUE;

        for (int num : arr) {
            if (num <= first) {
                first = num;
            } else if (num <= second) {
                second = num;
                prevFirst = first;
            } else {
                ans.add(prevFirst);
                ans.add(second);
                ans.add(num);
                return ans;
            }
        }
        return ans;
    }
}
