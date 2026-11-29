import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> ans = new ArrayList<>();
        int[] lastIndex = new int[26];
        
        // Har character ka last index store karo
        for (int i = 0; i < s.length(); i++) {
            lastIndex[s.charAt(i) - 'a'] = i;
        }
        
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            end = Math.max(end, lastIndex[s.charAt(i) - 'a']);
            
            // Agar current index end ke barabar hai, matlab ek part complete ho gaya
            if (i == end) {
                ans.add(end - start + 1);
                start = end + 1;
            }
        }
        
        return ans;
    }
}