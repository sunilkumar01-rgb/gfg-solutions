class Solution {
    private Boolean[][][] memo;
    private String s1, s2;
    private int n1, n2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.n1 = s1.length();
        this.n2 = s2.length();
        
        // Max possible difference is around 999, so offset diff by 1000 (range 0..2000)
        this.memo = new Boolean[n1 + 1][n2 + 1][2001];
        
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n1 && j == n2) {
            return diff == 0;
        }

        if (memo[i][j][diff + 1000] != null) {
            return memo[i][j][diff + 1000];
        }

        boolean res = false;

        // Case 1: s1[i] is a digit -> parse 1 to 3 consecutive digits
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < n1 && k < i + 3 && Character.isDigit(s1.charAt(k)); k++) {
                val = val * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 2: s2[j] is a digit -> parse 1 to 3 consecutive digits
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < n2 && k < j + 3 && Character.isDigit(s2.charAt(k)); k++) {
                val = val * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - val)) {
                    res = true;
                    break;
                }
            }
        }
        // Case 3: s1 has remaining wildcard length (diff > 0) and s2[j] is a letter
        else if (diff > 0 && j < n2) {
            res = dfs(i, j + 1, diff - 1);
        }
        // Case 4: s2 has remaining wildcard length (diff < 0) and s1[i] is a letter
        else if (diff < 0 && i < n1) {
            res = dfs(i + 1, j, diff + 1);
        }
        // Case 5: diff == 0 and both are letters -> they must match
        else if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
            res = dfs(i + 1, j + 1, 0);
        }

        return memo[i][j][diff + 1000] = res;
    }
}
