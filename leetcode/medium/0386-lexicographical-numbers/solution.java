import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> ans = new ArrayList<>();
        int curr = 1;
        
        for (int i = 1; i <= n; i++) {
            ans.add(curr);
            
            // Agar curr * 10 <= n hai, toh next number usi ka child hoga
            if (curr * 10 <= n) {
                curr *= 10;
            } else {
                // Warna next sibling par jao
                if (curr >= n) {
                    curr /= 10;
                }
                curr++;
                // Trailing zeros ko remove karo (jaise 19 ke baad 2 aana chahiye, 20 nahi)
                while (curr % 10 == 0) {
                    curr /= 10;
                }
            }
        }
        
        return ans;
    }
}