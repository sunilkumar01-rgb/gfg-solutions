import java.util.HashMap;
import java.util.HashSet;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // Mapping ko store karne ke liye set use karenge (char -> set of chars)
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }
        
        int n = s.length();
        int m = sub.length();
        
        // Har possible starting point par check karo
        for (int i = 0; i <= n - m; i++) {
            boolean isMatch = true;
            
            for (int j = 0; j < m; j++) {
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                
                // Agar characters same hain, toh match hai
                if (sChar == subChar) {
                    continue;
                }
                
                // Agar alag hain, toh check karo ki kya mapping allowed hai
                if (map.containsKey(subChar) && map.get(subChar).contains(sChar)) {
                    continue;
                }
                
                // Agar mapping bhi allowed nahi hai, toh match fail
                isMatch = false;
                break;
            }
            
            if (isMatch) return true;
        }
        
        return false;
    }
}