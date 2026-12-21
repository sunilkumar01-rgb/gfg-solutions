import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        Map<Integer, List<String>> memo = new HashMap<>();
        return dfs(s, 0, dict, memo);
    }

    private List<String> dfs(String s, int start, Set<String> dict, Map<Integer, List<String>> memo) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> sentences = new ArrayList<>();

        // Base case: reached the end of the string
        if (start == s.length()) {
            sentences.add("");
            return sentences;
        }

        // Try every possible prefix substring s[start ... end - 1]
        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);
            if (dict.contains(word)) {
                List<String> subSentences = dfs(s, end, dict, memo);
                for (String sub : subSentences) {
                    sentences.add(sub.isEmpty() ? word : word + " " + sub);
                }
            }
        }

        memo.put(start, sentences);
        return sentences;
    }
}
