# Word Ladder II

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

A **transformation sequence** from word `beginWord` to word `endWord` using a dictionary `wordList` is a sequence of words `beginWord -> s1 -> s2 ->... -> sk` such that:

- Every adjacent pair of words differs by a single letter.
- Every `si` for `1 <= i <= k` is in `wordList`. Note that `beginWord` does not need to be in `wordList`.
- `sk == endWord`

Given two words, `beginWord` and `endWord`, and a dictionary `wordList`, return *all the **shortest transformation sequences** from* `beginWord` *to* `endWord` *, or an empty list if no such sequence exists. Each sequence should be returned as a list of the words* `[beginWord, s1, s2,..., sk]`.

 

Original
Java
 **Example 1:** 

```
Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
Output: [["hit","hot","dot","dog","cog"],["hit","hot","lot","log","cog"]]
Explanation: There are 2 shortest transformation sequences:
"hit" -> "hot" -> "dot" -> "dog" -> "cog"
"hit" -> "hot" -> "lot" -> "log" -> "cog"

```

 **Example 2:** 

```
Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log"]
Output: []
Explanation: The endWord "cog" is not in wordList, therefore there is no valid transformation sequence.

```

 

 **Constraints:** 

- `1 <= beginWord.length <= 5`
- `endWord.length == beginWord.length`
- `1 <= wordList.length <= 500`
- `wordList[i].length == beginWord.length`
- `beginWord`, `endWord`, and `wordList[i]` consist of lowercase English letters.
- `beginWord != endWord`
- All the words in `wordList` are **unique**.
- The **sum** of all shortest transformation sequences does not exceed `105`.

## Solution

**Language:** Java  
**Runtime:** 18 ms (beats 57.90%)  
**Memory:** 46.9 MB (beats 31.74%)  
**Submitted:** 2026-12-26T06:23:10.627Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/word-ladder-ii/)