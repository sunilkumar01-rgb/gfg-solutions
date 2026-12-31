# Initial Arrangement of Cards

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given **n** cards numbered from **1** to **n**, find an initial arrangement of these cards such that the following process removes the cards in the order 1, 2, 3, …, n.

Do the following for every number k from 1 to n:

- Move the first k cards one at a time. Each time, take the card from the front and place it at the back of the deck.
- After performing these k moves, remove the card at the front of the deck.
- The removed card must be equal to k. If it is, continue to the next value of k. Otherwise, the arrangement is invalid.

Return the initial arrangement of the cards.

 **Note:** Exactly one valid arrangement exists for every n.

 **Examples:** 

```
Input: n = 4
Output: [2, 1, 4, 3]
Explanation:
We initially have [2, 1, 4, 3]
Step1, we move the first card to the end. Deck now is: [1, 4, 3, 2]
Step2, we get 1. Hence we remove it. Deck now is: [4, 3, 2]
Step3, we move the 2 front cards one by one to the end ([4, 3, 2] -> [3, 2, 4] -> [2, 4, 3]). Deck now is: [2, 4, 3]
Step4, we get 2. Hence we remove it. Deck now is: [4, 3]
Step5, we move the first 3 cards, [4, 3] -> [3, 4] -> [4, 3] -> [3, 4]. Deck now is: [3, 4] 
Step6, we get 3. Hence we remove it. Deck now is: [4]. Finally, we're left with a single card and thus, we stop. 
``` ```
Input: n = 3
Output: [3, 1, 2]
Explanation:
We initially have [3, 1, 2]
Step1, we move the first card to the end. Deck now is: [1, 2, 3]
Step2, we get 1. Hence we remove it. Deck now is: [2, 3]
Step3, we move the 2 front cards one by one to the end ([2, 3] -> [3, 2] -> [2, 3]). Deck now is: [2, 3]
Step4, we get 2. Hence we remove it. Deck now is: [3]. Finally, we're left with single card and thus, we stop.
```

## Solution

**Language:** Java  
**Runtime:** 1.35 s  
**Memory:** N/A  
**Submitted:** 2026-12-31T08:48:45.558Z  

```java
import java.util.ArrayList;

class Solution {
    public ArrayList<Integer> rotation(int n) {
        int[] bit = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            add(bit, n, i, 1);
        }

        int[] ans = new int[n];
        int currentRank = 0; // 0-based rank among currently available empty slots

        for (int k = 1; k <= n; k++) {
            int rem = n - k + 1;
            int targetRank = (currentRank + k) % rem + 1; // 1-based rank to pick
            int pos = findKth(bit, n, targetRank);

            ans[pos - 1] = k;
            add(bit, n, pos, -1); // Slot occupied mark karein
            currentRank = targetRank - 1;
        }

        ArrayList<Integer> res = new ArrayList<>(n);
        for (int x : ans) {
            res.add(x);
        }
        return res;
    }

    private void add(int[] bit, int n, int idx, int val) {
        while (idx <= n) {
            bit[idx] += val;
            idx += idx & -idx;
        }
    }

    // Binary lifting se O(log n) mein k-th empty slot dhundhein
    private int findKth(int[] bit, int n, int k) {
        int idx = 0;
        int bitMask = Integer.highestOneBit(n);
        while (bitMask > 0) {
            int next = idx + bitMask;
            if (next <= n && bit[next] < k) {
                k -= bit[next];
                idx = next;
            }
            bitMask >>= 1;
        }
        return idx + 1;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/card-rotation5834/1)