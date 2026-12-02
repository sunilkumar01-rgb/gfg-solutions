# Longest Repeating Character Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string  **s** of length  **n**  consisting of uppercase English letters and an integer  **k**, you are allowed to perform **at most**  k operations.  In each operation, you can change any character of the string to any other uppercase English letter.

Determine the length of the longest substring that can be transformed into a string with all identical characters after performing at most k such operations.

 **Examples:** 

```
Input: s = "ABBA", k = 2 
Output: 4 
Explanation: The string "ABBA" can be fully converted into the same character using at most 2 changes. By replacing both 'A' with 'B', it becomes "BBBB". Hence, the maximum length is 4.

```

```
Input: s = "ADBD", k = 1
Output: 3
Explanation: In the string "ADBD", we can make at most 1 change. By changing 'B' to 'D', the string becomes "ADDD", which contains a substring "DDD" of length 3.
```

**Constraints:
**1 ≤ n, k ≤ 105
s consists of only uppercase English letters.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T17:26:12.154Z  

```java
class Solution {
    public int longestSubstr(String s, int k) {
        int[] count = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            // Current character ki frequency badhao
            count[s.charAt(right) - 'A']++;

            // Window me sabse zyada baar aane wale character ki frequency track karo
            maxFreq = Math.max(maxFreq, count[s.charAt(right) - 'A']);

            // Agar window size - maxFreq > k, matlab k se zyada characters replace karne padenge
            // Toh window ko left se shrink karo
            if ((right - left + 1) - maxFreq > k) {
                count[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/longest-repeating-character-replacement/1)