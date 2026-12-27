class Solution {
    public void removeCharacter(StringBuilder s, char c) {
        int idx = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != c) {
                s.setCharAt(idx++, ch);
            }
        }

        s.setLength(idx);
    }
}
