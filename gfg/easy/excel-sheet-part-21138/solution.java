class Solution {
    public int excelColumnNumber(String s) {
        int result = 0;

        for (int i = 0; i < s.length(); i++) {
            // Har character ko 1-26 me convert karo (A=1, B=2, ..., Z=26)
            int val = s.charAt(i) - 'A' + 1;

            // Base-26 logic: Pichle result ko 26 se multiply karo aur current value jodo
            result = result * 26 + val;
        }

        return result;
    }
}