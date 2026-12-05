import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> ans = new ArrayList<>();
        if (num == null || num.length() == 0) return ans;
        backtrack(num, target, 0, 0, 0, "", ans);
        return ans;
    }
    
    private void backtrack(String num, int target, int index, long currentVal, long prevVal, String path, List<String> ans) {
        if (index == num.length()) {
            if (currentVal == target) {
                ans.add(path);
            }
            return;
        }
        
        for (int i = index; i < num.length(); i++) {
            // Leading zeros allowed nahi hain (except "0" itself)
            if (i != index && num.charAt(index) == '0') break;
            
            long val = Long.parseLong(num.substring(index, i + 1));
            
            if (index == 0) {
                // Pehla number, koi operator nahi
                backtrack(num, target, i + 1, val, val, path + val, ans);
            } else {
                // Addition
                backtrack(num, target, i + 1, currentVal + val, val, path + "+" + val, ans);
                // Subtraction
                backtrack(num, target, i + 1, currentVal - val, -val, path + "-" + val, ans);
                // Multiplication (Backtrack logic: (currentVal - prevVal) + (prevVal * val))
                backtrack(num, target, i + 1, currentVal - prevVal + prevVal * val, prevVal * val, path + "*" + val, ans);
            }
        }
    }
}