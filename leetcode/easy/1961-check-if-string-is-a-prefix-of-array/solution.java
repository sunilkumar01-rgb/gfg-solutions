class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            // If combined length exceeds s, s stops mid-word (invalid)
            if (sb.length() > s.length()) {
                return false;
            }

            // Once lengths match, check if the strings are identical
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
        }

        // Ran out of words before reaching s.length()
        return false;
    }
}
