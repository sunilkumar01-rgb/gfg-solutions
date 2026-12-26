import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        
        // Har bulb ka state flip karein
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        
        // 1 se 100 tak iterate karein taaki answer automatically sorted mile
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                ans.add(i);
            }
        }
        
        return ans;
    }
}
