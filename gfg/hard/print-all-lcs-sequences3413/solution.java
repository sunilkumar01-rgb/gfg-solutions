import java.util.*;

class Solution {
    public ArrayList<String> allLCS(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // 1. LCS DP Table
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // 2. Memoization Table (to store LCS strings for each state)
        Map<String, Set<String>> memo = new HashMap<>();

        Set<String> result = backtrack(s1, s2, n, m, dp, memo);

        if (result.isEmpty()) {
            result.add("");
        }

        ArrayList<String> ans = new ArrayList<>(result);
        Collections.sort(ans);
        return ans;
    }

    private Set<String> backtrack(String s1, String s2, int i, int j, int[][] dp, Map<String, Set<String>> memo) {
        String key = i + "," + j;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        Set<String> result = new HashSet<>();

        if (i == 0 || j == 0) {
            result.add("");
            memo.put(key, result);
            return result;
        }

        if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
            Set<String> prev = backtrack(s1, s2, i - 1, j - 1, dp, memo);
            for (String str : prev) {
                result.add(str + s1.charAt(i - 1));
            }
        } else {
            if (dp[i - 1][j] >= dp[i][j - 1]) {
                result.addAll(backtrack(s1, s2, i - 1, j, dp, memo));
            }
            if (dp[i][j - 1] >= dp[i - 1][j]) {
                result.addAll(backtrack(s1, s2, i, j - 1, dp, memo));
            }
        }

        memo.put(key, result);
        return result;
    }
}