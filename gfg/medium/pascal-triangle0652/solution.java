import java.util.ArrayList;

class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        ArrayList<Integer> ans = new ArrayList<>();

        // nCr formula: C(n-1, i) se row ke elements nikaalo
        long prev = 1;
        ans.add(1); // Pehla element hamesha 1 hota hai

        for (int i = 1; i < n; i++) {
            // Current element = (prev * (n - i)) / i
            long curr = (prev * (n - i)) / i;
            ans.add((int) curr);
            prev = curr;
        }

        return ans;
    }
}