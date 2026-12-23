import java.util.Arrays;

class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastPos = new int[26];
        Arrays.fill(lastPos, -1);

        long totalAppeal = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            // Valid start indices: (lastPos[ch] + 1) to i -> (i - lastPos[ch]) choices
            // Valid end indices: i to (n - 1) -> (n - i) choices
            totalAppeal += (long) (i - lastPos[ch]) * (n - i);
            lastPos[ch] = i;
        }

        return totalAppeal;
    }
}
