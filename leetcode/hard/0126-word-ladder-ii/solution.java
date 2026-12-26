import java.util.*;

class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        List<List<String>> res = new ArrayList<>();
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return res;

        Map<String, Integer> dist = new HashMap<>();
        dist.put(beginWord, 0);

        // Step 1: BFS se shortest distance map banayein
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        boolean found = false;

        while (!queue.isEmpty() && !found) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                int currDist = dist.get(curr);
                char[] chars = curr.toCharArray();

                for (int j = 0; j < chars.length; j++) {
                    char orig = chars[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        chars[j] = c;
                        String next = new String(chars);

                        if (dict.contains(next) && !dist.containsKey(next)) {
                            dist.put(next, currDist + 1);
                            if (next.equals(endWord)) {
                                found = true;
                            } else {
                                queue.offer(next);
                            }
                        }
                    }
                    chars[j] = orig;
                }
            }
        }

        // Step 2: endWord se beginWord tak DFS se valid shortest paths collect karein
        if (found) {
            List<String> path = new ArrayList<>();
            path.add(endWord);
            dfs(endWord, beginWord, dist, path, res);
        }
        return res;
    }

    private void dfs(String curr, String beginWord, Map<String, Integer> dist, List<String> path, List<List<String>> res) {
        if (curr.equals(beginWord)) {
            List<String> validPath = new ArrayList<>(path);
            Collections.reverse(validPath);
            res.add(validPath);
            return;
        }

        int currDist = dist.get(curr);
        char[] chars = curr.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char orig = chars[i];
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == orig) continue;
                chars[i] = c;
                String prev = new String(chars);

                if (dist.containsKey(prev) && dist.get(prev) == currDist - 1) {
                    path.add(prev);
                    dfs(prev, beginWord, dist, path, res);
                    path.remove(path.size() - 1);
                }
            }
            chars[i] = orig;
        }
    }
}
