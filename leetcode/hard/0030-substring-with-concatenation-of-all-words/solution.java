import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s.isEmpty() || words.length == 0) return result;

        int wordLen = words[0].length();
        int wordCount = words.length;
        int n = s.length();

        Map<String, Integer> targetFreq = new HashMap<>();
        for (String w : words) {
            targetFreq.put(w, targetFreq.getOrDefault(w, 0) + 1);
        }

        // Slide window for each alignment offset (0 to wordLen - 1)
        for (int offset = 0; offset < wordLen; offset++) {
            int left = offset;
            int count = 0;
            Map<String, Integer> windowFreq = new HashMap<>();

            for (int right = offset; right + wordLen <= n; right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (targetFreq.containsKey(word)) {
                    windowFreq.put(word, windowFreq.getOrDefault(word, 0) + 1);
                    count++;

                    // Shrink from left if 'word' appears more times than allowed
                    while (windowFreq.get(word) > targetFreq.get(word)) {
                        String leftWord = s.substring(left, left + wordLen);
                        windowFreq.put(leftWord, windowFreq.get(leftWord) - 1);
                        count--;
                        left += wordLen;
                    }

                    // All words matched in exact frequency
                    if (count == wordCount) {
                        result.add(left);
                    }
                } else {
                    // Reset window when an invalid word breaks the chain
                    windowFreq.clear();
                    count = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
}
