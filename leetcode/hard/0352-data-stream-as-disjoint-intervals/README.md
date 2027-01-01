# Data Stream as Disjoint Intervals

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given a data stream input of non-negative integers `a1, a2,..., an`, summarize the numbers seen so far as a list of disjoint intervals.

Implement the `SummaryRanges` class:

- `SummaryRanges()` Initializes the object with an empty stream.
- `void addNum(int value)` Adds the integer `value` to the stream.
- `int[][] getIntervals()` Returns a summary of the integers in the stream currently as a list of disjoint intervals `[starti, endi]`. The answer should be sorted by `starti`.

 

 **Example 1:** 

```
Input
["SummaryRanges", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals", "addNum", "getIntervals"]
[[], [1], [], [3], [], [7], [], [2], [], [6], []]
Output
[null, null, [[1, 1]], null, [[1, 1], [3, 3]], null, [[1, 1], [3, 3], [7, 7]], null, [[1, 3], [7, 7]], null, [[1, 3], [6, 7]]]

Explanation
SummaryRanges summaryRanges = new SummaryRanges();
summaryRanges.addNum(1); // arr = [1]
summaryRanges.getIntervals(); // return [[1, 1]]
summaryRanges.addNum(3); // arr = [1, 3]
summaryRanges.getIntervals(); // return [[1, 1], [3, 3]]
summaryRanges.addNum(7); // arr = [1, 3, 7]
summaryRanges.getIntervals(); // return [[1, 1], [3, 3], [7, 7]]
summaryRanges.addNum(2); // arr = [1, 2, 3, 7]
summaryRanges.getIntervals(); // return [[1, 3], [7, 7]]
summaryRanges.addNum(6); // arr = [1, 2, 3, 6, 7]
summaryRanges.getIntervals(); // return [[1, 3], [6, 7]]

```

 

 **Constraints:** 

- `0 <= value <= 104`
- At most `3 * 104` calls will be made to `addNum` and `getIntervals`.
- At most `102` calls will be made to `getIntervals`.

 

 **Follow up:** What if there are lots of merges and the number of disjoint intervals is small compared to the size of the data stream?

## Solution

**Language:** Java  
**Runtime:** 26 ms (beats 13.42%)  
**Memory:** 45 MB (beats 23.73%)  
**Submitted:** 2027-01-01T11:59:02.307Z  

```java
import java.util.*;

class SummaryRanges {
    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        if (map.containsKey(value)) return;

        Integer l = map.floorKey(value);
        Integer h = map.ceilingKey(value);

        if (l != null && map.get(l) >= value) return;

        boolean mergeLeft = (l != null && map.get(l) + 1 == value);
        boolean mergeRight = (h != null && h - 1 == value);

        if (mergeLeft && mergeRight) {
            map.put(l, map.get(h));
            map.remove(h);
        } else if (mergeLeft) {
            map.put(l, value);
        } else if (mergeRight) {
            map.put(value, map.get(h));
            map.remove(h);
        } else {
            map.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[map.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> e : map.entrySet()) {
            res[i][0] = e.getKey();
            res[i][1] = e.getValue();
            i++;
        }
        return res;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/data-stream-as-disjoint-intervals/)