class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String temp = s + "#" + rev;
        
        int[] lps = new int[temp.length()];
        int len = 0;
        
        for (int i = 1; i < temp.length(); i++) {
            while (len > 0 && temp.charAt(i) != temp.charAt(len)) {
                len = lps[len - 1];
            }
            if (temp.charAt(i) == temp.charAt(len)) {
                len++;
            }
            lps[i] = len;
        }
        
        int palinPrefixLen = lps[temp.length() - 1];
        String suffixToAdd = new StringBuilder(s.substring(palinPrefixLen)).reverse().toString();
        return suffixToAdd + s;
    }
}
